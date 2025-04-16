package ru.vistar.demo.customers.web.rest;

import static org.assertj.core.api.Assertions.assertThat;
import static org.hamcrest.Matchers.hasItem;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;
import static ru.vistar.demo.customers.domain.CustomersAsserts.*;
import static ru.vistar.demo.customers.web.rest.TestUtil.createUpdateProxyForBean;
import static ru.vistar.demo.customers.web.rest.TestUtil.sameInstant;

import com.fasterxml.jackson.databind.ObjectMapper;
import jakarta.persistence.EntityManager;
import java.time.Instant;
import java.time.ZoneId;
import java.time.ZoneOffset;
import java.time.ZonedDateTime;
import java.time.temporal.ChronoUnit;
import java.util.Random;
import java.util.concurrent.atomic.AtomicLong;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.http.MediaType;
import org.springframework.security.test.context.support.WithMockUser;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.transaction.annotation.Transactional;
import ru.vistar.demo.customers.IntegrationTest;
import ru.vistar.demo.customers.domain.Customers;
import ru.vistar.demo.customers.domain.enumeration.Sex;
import ru.vistar.demo.customers.repository.CustomersRepository;
import ru.vistar.demo.customers.service.dto.CustomersDTO;
import ru.vistar.demo.customers.service.mapper.CustomersMapper;

/**
 * Integration tests for the {@link CustomersResource} REST controller.
 */
@IntegrationTest
@AutoConfigureMockMvc
@WithMockUser
class CustomersResourceIT {

    private static final String DEFAULT_FIRST_NAME = "AAAAAAAAAA";
    private static final String UPDATED_FIRST_NAME = "BBBBBBBBBB";

    private static final String DEFAULT_LAST_NAME = "AAAAAAAAAA";
    private static final String UPDATED_LAST_NAME = "BBBBBBBBBB";

    private static final String DEFAULT_MIDDLE_NAME = "AAAAAAAAAA";
    private static final String UPDATED_MIDDLE_NAME = "BBBBBBBBBB";

    private static final Sex DEFAULT_SEX = Sex.FEMALE;
    private static final Sex UPDATED_SEX = Sex.MALE;

    private static final Instant DEFAULT_BIRTHDAY = Instant.ofEpochMilli(0L);
    private static final Instant UPDATED_BIRTHDAY = Instant.now().truncatedTo(ChronoUnit.MILLIS);

    private static final ZonedDateTime DEFAULT_CREATE_TIME = ZonedDateTime.ofInstant(Instant.ofEpochMilli(0L), ZoneOffset.UTC);
    private static final ZonedDateTime UPDATED_CREATE_TIME = ZonedDateTime.now(ZoneId.systemDefault()).withNano(0);
    private static final ZonedDateTime SMALLER_CREATE_TIME = ZonedDateTime.ofInstant(Instant.ofEpochMilli(-1L), ZoneOffset.UTC);

    private static final ZonedDateTime DEFAULT_LAST_UPDATE_TIME = ZonedDateTime.ofInstant(Instant.ofEpochMilli(0L), ZoneOffset.UTC);
    private static final ZonedDateTime UPDATED_LAST_UPDATE_TIME = ZonedDateTime.now(ZoneId.systemDefault()).withNano(0);
    private static final ZonedDateTime SMALLER_LAST_UPDATE_TIME = ZonedDateTime.ofInstant(Instant.ofEpochMilli(-1L), ZoneOffset.UTC);

    private static final String ENTITY_API_URL = "/api/customers";
    private static final String ENTITY_API_URL_ID = ENTITY_API_URL + "/{customerId}";

    private static Random random = new Random();
    private static AtomicLong longCount = new AtomicLong(random.nextInt() + (2 * Integer.MAX_VALUE));

    @Autowired
    private ObjectMapper om;

    @Autowired
    private CustomersRepository customersRepository;

    @Autowired
    private CustomersMapper customersMapper;

    @Autowired
    private EntityManager em;

    @Autowired
    private MockMvc restCustomersMockMvc;

    private Customers customers;

    private Customers insertedCustomers;

    /**
     * Create an entity for this test.
     *
     * This is a static method, as tests for other entities might also need it,
     * if they test an entity which requires the current entity.
     */
    public static Customers createEntity() {
        return new Customers()
            .firstName(DEFAULT_FIRST_NAME)
            .lastName(DEFAULT_LAST_NAME)
            .middleName(DEFAULT_MIDDLE_NAME)
            .sex(DEFAULT_SEX)
            .birthday(DEFAULT_BIRTHDAY)
            .createTime(DEFAULT_CREATE_TIME)
            .lastUpdateTime(DEFAULT_LAST_UPDATE_TIME);
    }

    /**
     * Create an updated entity for this test.
     *
     * This is a static method, as tests for other entities might also need it,
     * if they test an entity which requires the current entity.
     */
    public static Customers createUpdatedEntity() {
        return new Customers()
            .firstName(UPDATED_FIRST_NAME)
            .lastName(UPDATED_LAST_NAME)
            .middleName(UPDATED_MIDDLE_NAME)
            .sex(UPDATED_SEX)
            .birthday(UPDATED_BIRTHDAY)
            .createTime(UPDATED_CREATE_TIME)
            .lastUpdateTime(UPDATED_LAST_UPDATE_TIME);
    }

    @BeforeEach
    public void initTest() {
        customers = createEntity();
    }

    @AfterEach
    public void cleanup() {
        if (insertedCustomers != null) {
            customersRepository.delete(insertedCustomers);
            insertedCustomers = null;
        }
    }

    @Test
    @Transactional
    void createCustomers() throws Exception {
        long databaseSizeBeforeCreate = getRepositoryCount();
        // Create the Customers
        CustomersDTO customersDTO = customersMapper.toDto(customers);
        var returnedCustomersDTO = om.readValue(
            restCustomersMockMvc
                .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(customersDTO)))
                .andExpect(status().isCreated())
                .andReturn()
                .getResponse()
                .getContentAsString(),
            CustomersDTO.class
        );

        // Validate the Customers in the database
        assertIncrementedRepositoryCount(databaseSizeBeforeCreate);
        var returnedCustomers = customersMapper.toEntity(returnedCustomersDTO);
        assertCustomersUpdatableFieldsEquals(returnedCustomers, getPersistedCustomers(returnedCustomers));

        insertedCustomers = returnedCustomers;
    }

    @Test
    @Transactional
    void createCustomersWithExistingId() throws Exception {
        // Create the Customers with an existing ID
        customers.setCustomerId(1L);
        CustomersDTO customersDTO = customersMapper.toDto(customers);

        long databaseSizeBeforeCreate = getRepositoryCount();

        // An entity with an existing ID cannot be created, so this API call must fail
        restCustomersMockMvc
            .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(customersDTO)))
            .andExpect(status().isBadRequest());

        // Validate the Customers in the database
        assertSameRepositoryCount(databaseSizeBeforeCreate);
    }

    @Test
    @Transactional
    void checkFirstNameIsRequired() throws Exception {
        long databaseSizeBeforeTest = getRepositoryCount();
        // set the field null
        customers.setFirstName(null);

        // Create the Customers, which fails.
        CustomersDTO customersDTO = customersMapper.toDto(customers);

        restCustomersMockMvc
            .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(customersDTO)))
            .andExpect(status().isBadRequest());

        assertSameRepositoryCount(databaseSizeBeforeTest);
    }

    @Test
    @Transactional
    void checkLastNameIsRequired() throws Exception {
        long databaseSizeBeforeTest = getRepositoryCount();
        // set the field null
        customers.setLastName(null);

        // Create the Customers, which fails.
        CustomersDTO customersDTO = customersMapper.toDto(customers);

        restCustomersMockMvc
            .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(customersDTO)))
            .andExpect(status().isBadRequest());

        assertSameRepositoryCount(databaseSizeBeforeTest);
    }

    @Test
    @Transactional
    void checkMiddleNameIsRequired() throws Exception {
        long databaseSizeBeforeTest = getRepositoryCount();
        // set the field null
        customers.setMiddleName(null);

        // Create the Customers, which fails.
        CustomersDTO customersDTO = customersMapper.toDto(customers);

        restCustomersMockMvc
            .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(customersDTO)))
            .andExpect(status().isBadRequest());

        assertSameRepositoryCount(databaseSizeBeforeTest);
    }

    @Test
    @Transactional
    void checkSexIsRequired() throws Exception {
        long databaseSizeBeforeTest = getRepositoryCount();
        // set the field null
        customers.setSex(null);

        // Create the Customers, which fails.
        CustomersDTO customersDTO = customersMapper.toDto(customers);

        restCustomersMockMvc
            .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(customersDTO)))
            .andExpect(status().isBadRequest());

        assertSameRepositoryCount(databaseSizeBeforeTest);
    }

    @Test
    @Transactional
    void checkBirthdayIsRequired() throws Exception {
        long databaseSizeBeforeTest = getRepositoryCount();
        // set the field null
        customers.setBirthday(null);

        // Create the Customers, which fails.
        CustomersDTO customersDTO = customersMapper.toDto(customers);

        restCustomersMockMvc
            .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(customersDTO)))
            .andExpect(status().isBadRequest());

        assertSameRepositoryCount(databaseSizeBeforeTest);
    }

    @Test
    @Transactional
    void checkCreateTimeIsRequired() throws Exception {
        long databaseSizeBeforeTest = getRepositoryCount();
        // set the field null
        customers.setCreateTime(null);

        // Create the Customers, which fails.
        CustomersDTO customersDTO = customersMapper.toDto(customers);

        restCustomersMockMvc
            .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(customersDTO)))
            .andExpect(status().isBadRequest());

        assertSameRepositoryCount(databaseSizeBeforeTest);
    }

    @Test
    @Transactional
    void checkLastUpdateTimeIsRequired() throws Exception {
        long databaseSizeBeforeTest = getRepositoryCount();
        // set the field null
        customers.setLastUpdateTime(null);

        // Create the Customers, which fails.
        CustomersDTO customersDTO = customersMapper.toDto(customers);

        restCustomersMockMvc
            .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(customersDTO)))
            .andExpect(status().isBadRequest());

        assertSameRepositoryCount(databaseSizeBeforeTest);
    }

    @Test
    @Transactional
    void getAllCustomers() throws Exception {
        // Initialize the database
        insertedCustomers = customersRepository.saveAndFlush(customers);

        // Get all the customersList
        restCustomersMockMvc
            .perform(get(ENTITY_API_URL + "?sort=customerId,desc"))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(jsonPath("$.[*].customerId").value(hasItem(customers.getCustomerId().intValue())))
            .andExpect(jsonPath("$.[*].firstName").value(hasItem(DEFAULT_FIRST_NAME)))
            .andExpect(jsonPath("$.[*].lastName").value(hasItem(DEFAULT_LAST_NAME)))
            .andExpect(jsonPath("$.[*].middleName").value(hasItem(DEFAULT_MIDDLE_NAME)))
            .andExpect(jsonPath("$.[*].sex").value(hasItem(DEFAULT_SEX.toString())))
            .andExpect(jsonPath("$.[*].birthday").value(hasItem(DEFAULT_BIRTHDAY.toString())))
            .andExpect(jsonPath("$.[*].createTime").value(hasItem(sameInstant(DEFAULT_CREATE_TIME))))
            .andExpect(jsonPath("$.[*].lastUpdateTime").value(hasItem(sameInstant(DEFAULT_LAST_UPDATE_TIME))));
    }

    @Test
    @Transactional
    void getCustomers() throws Exception {
        // Initialize the database
        insertedCustomers = customersRepository.saveAndFlush(customers);

        // Get the customers
        restCustomersMockMvc
            .perform(get(ENTITY_API_URL_ID, customers.getCustomerId()))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(jsonPath("$.customerId").value(customers.getCustomerId().intValue()))
            .andExpect(jsonPath("$.firstName").value(DEFAULT_FIRST_NAME))
            .andExpect(jsonPath("$.lastName").value(DEFAULT_LAST_NAME))
            .andExpect(jsonPath("$.middleName").value(DEFAULT_MIDDLE_NAME))
            .andExpect(jsonPath("$.sex").value(DEFAULT_SEX.toString()))
            .andExpect(jsonPath("$.birthday").value(DEFAULT_BIRTHDAY.toString()))
            .andExpect(jsonPath("$.createTime").value(sameInstant(DEFAULT_CREATE_TIME)))
            .andExpect(jsonPath("$.lastUpdateTime").value(sameInstant(DEFAULT_LAST_UPDATE_TIME)));
    }

    @Test
    @Transactional
    void getCustomersByIdFiltering() throws Exception {
        // Initialize the database
        insertedCustomers = customersRepository.saveAndFlush(customers);

        Long id = customers.getCustomerId();

        defaultCustomersFiltering("customerId.equals=" + id, "customerId.notEquals=" + id);

        defaultCustomersFiltering("customerId.greaterThanOrEqual=" + id, "customerId.greaterThan=" + id);

        defaultCustomersFiltering("customerId.lessThanOrEqual=" + id, "customerId.lessThan=" + id);
    }

    @Test
    @Transactional
    void getAllCustomersByFirstNameIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedCustomers = customersRepository.saveAndFlush(customers);

        // Get all the customersList where firstName equals to
        defaultCustomersFiltering("firstName.equals=" + DEFAULT_FIRST_NAME, "firstName.equals=" + UPDATED_FIRST_NAME);
    }

    @Test
    @Transactional
    void getAllCustomersByFirstNameIsInShouldWork() throws Exception {
        // Initialize the database
        insertedCustomers = customersRepository.saveAndFlush(customers);

        // Get all the customersList where firstName in
        defaultCustomersFiltering("firstName.in=" + DEFAULT_FIRST_NAME + "," + UPDATED_FIRST_NAME, "firstName.in=" + UPDATED_FIRST_NAME);
    }

    @Test
    @Transactional
    void getAllCustomersByFirstNameIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedCustomers = customersRepository.saveAndFlush(customers);

        // Get all the customersList where firstName is not null
        defaultCustomersFiltering("firstName.specified=true", "firstName.specified=false");
    }

    @Test
    @Transactional
    void getAllCustomersByFirstNameContainsSomething() throws Exception {
        // Initialize the database
        insertedCustomers = customersRepository.saveAndFlush(customers);

        // Get all the customersList where firstName contains
        defaultCustomersFiltering("firstName.contains=" + DEFAULT_FIRST_NAME, "firstName.contains=" + UPDATED_FIRST_NAME);
    }

    @Test
    @Transactional
    void getAllCustomersByFirstNameNotContainsSomething() throws Exception {
        // Initialize the database
        insertedCustomers = customersRepository.saveAndFlush(customers);

        // Get all the customersList where firstName does not contain
        defaultCustomersFiltering("firstName.doesNotContain=" + UPDATED_FIRST_NAME, "firstName.doesNotContain=" + DEFAULT_FIRST_NAME);
    }

    @Test
    @Transactional
    void getAllCustomersByLastNameIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedCustomers = customersRepository.saveAndFlush(customers);

        // Get all the customersList where lastName equals to
        defaultCustomersFiltering("lastName.equals=" + DEFAULT_LAST_NAME, "lastName.equals=" + UPDATED_LAST_NAME);
    }

    @Test
    @Transactional
    void getAllCustomersByLastNameIsInShouldWork() throws Exception {
        // Initialize the database
        insertedCustomers = customersRepository.saveAndFlush(customers);

        // Get all the customersList where lastName in
        defaultCustomersFiltering("lastName.in=" + DEFAULT_LAST_NAME + "," + UPDATED_LAST_NAME, "lastName.in=" + UPDATED_LAST_NAME);
    }

    @Test
    @Transactional
    void getAllCustomersByLastNameIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedCustomers = customersRepository.saveAndFlush(customers);

        // Get all the customersList where lastName is not null
        defaultCustomersFiltering("lastName.specified=true", "lastName.specified=false");
    }

    @Test
    @Transactional
    void getAllCustomersByLastNameContainsSomething() throws Exception {
        // Initialize the database
        insertedCustomers = customersRepository.saveAndFlush(customers);

        // Get all the customersList where lastName contains
        defaultCustomersFiltering("lastName.contains=" + DEFAULT_LAST_NAME, "lastName.contains=" + UPDATED_LAST_NAME);
    }

    @Test
    @Transactional
    void getAllCustomersByLastNameNotContainsSomething() throws Exception {
        // Initialize the database
        insertedCustomers = customersRepository.saveAndFlush(customers);

        // Get all the customersList where lastName does not contain
        defaultCustomersFiltering("lastName.doesNotContain=" + UPDATED_LAST_NAME, "lastName.doesNotContain=" + DEFAULT_LAST_NAME);
    }

    @Test
    @Transactional
    void getAllCustomersByMiddleNameIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedCustomers = customersRepository.saveAndFlush(customers);

        // Get all the customersList where middleName equals to
        defaultCustomersFiltering("middleName.equals=" + DEFAULT_MIDDLE_NAME, "middleName.equals=" + UPDATED_MIDDLE_NAME);
    }

    @Test
    @Transactional
    void getAllCustomersByMiddleNameIsInShouldWork() throws Exception {
        // Initialize the database
        insertedCustomers = customersRepository.saveAndFlush(customers);

        // Get all the customersList where middleName in
        defaultCustomersFiltering(
            "middleName.in=" + DEFAULT_MIDDLE_NAME + "," + UPDATED_MIDDLE_NAME,
            "middleName.in=" + UPDATED_MIDDLE_NAME
        );
    }

    @Test
    @Transactional
    void getAllCustomersByMiddleNameIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedCustomers = customersRepository.saveAndFlush(customers);

        // Get all the customersList where middleName is not null
        defaultCustomersFiltering("middleName.specified=true", "middleName.specified=false");
    }

    @Test
    @Transactional
    void getAllCustomersByMiddleNameContainsSomething() throws Exception {
        // Initialize the database
        insertedCustomers = customersRepository.saveAndFlush(customers);

        // Get all the customersList where middleName contains
        defaultCustomersFiltering("middleName.contains=" + DEFAULT_MIDDLE_NAME, "middleName.contains=" + UPDATED_MIDDLE_NAME);
    }

    @Test
    @Transactional
    void getAllCustomersByMiddleNameNotContainsSomething() throws Exception {
        // Initialize the database
        insertedCustomers = customersRepository.saveAndFlush(customers);

        // Get all the customersList where middleName does not contain
        defaultCustomersFiltering("middleName.doesNotContain=" + UPDATED_MIDDLE_NAME, "middleName.doesNotContain=" + DEFAULT_MIDDLE_NAME);
    }

    @Test
    @Transactional
    void getAllCustomersBySexIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedCustomers = customersRepository.saveAndFlush(customers);

        // Get all the customersList where sex equals to
        defaultCustomersFiltering("sex.equals=" + DEFAULT_SEX, "sex.equals=" + UPDATED_SEX);
    }

    @Test
    @Transactional
    void getAllCustomersBySexIsInShouldWork() throws Exception {
        // Initialize the database
        insertedCustomers = customersRepository.saveAndFlush(customers);

        // Get all the customersList where sex in
        defaultCustomersFiltering("sex.in=" + DEFAULT_SEX + "," + UPDATED_SEX, "sex.in=" + UPDATED_SEX);
    }

    @Test
    @Transactional
    void getAllCustomersBySexIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedCustomers = customersRepository.saveAndFlush(customers);

        // Get all the customersList where sex is not null
        defaultCustomersFiltering("sex.specified=true", "sex.specified=false");
    }

    @Test
    @Transactional
    void getAllCustomersByBirthdayIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedCustomers = customersRepository.saveAndFlush(customers);

        // Get all the customersList where birthday equals to
        defaultCustomersFiltering("birthday.equals=" + DEFAULT_BIRTHDAY, "birthday.equals=" + UPDATED_BIRTHDAY);
    }

    @Test
    @Transactional
    void getAllCustomersByBirthdayIsInShouldWork() throws Exception {
        // Initialize the database
        insertedCustomers = customersRepository.saveAndFlush(customers);

        // Get all the customersList where birthday in
        defaultCustomersFiltering("birthday.in=" + DEFAULT_BIRTHDAY + "," + UPDATED_BIRTHDAY, "birthday.in=" + UPDATED_BIRTHDAY);
    }

    @Test
    @Transactional
    void getAllCustomersByBirthdayIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedCustomers = customersRepository.saveAndFlush(customers);

        // Get all the customersList where birthday is not null
        defaultCustomersFiltering("birthday.specified=true", "birthday.specified=false");
    }

    @Test
    @Transactional
    void getAllCustomersByCreateTimeIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedCustomers = customersRepository.saveAndFlush(customers);

        // Get all the customersList where createTime equals to
        defaultCustomersFiltering("createTime.equals=" + DEFAULT_CREATE_TIME, "createTime.equals=" + UPDATED_CREATE_TIME);
    }

    @Test
    @Transactional
    void getAllCustomersByCreateTimeIsInShouldWork() throws Exception {
        // Initialize the database
        insertedCustomers = customersRepository.saveAndFlush(customers);

        // Get all the customersList where createTime in
        defaultCustomersFiltering(
            "createTime.in=" + DEFAULT_CREATE_TIME + "," + UPDATED_CREATE_TIME,
            "createTime.in=" + UPDATED_CREATE_TIME
        );
    }

    @Test
    @Transactional
    void getAllCustomersByCreateTimeIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedCustomers = customersRepository.saveAndFlush(customers);

        // Get all the customersList where createTime is not null
        defaultCustomersFiltering("createTime.specified=true", "createTime.specified=false");
    }

    @Test
    @Transactional
    void getAllCustomersByCreateTimeIsGreaterThanOrEqualToSomething() throws Exception {
        // Initialize the database
        insertedCustomers = customersRepository.saveAndFlush(customers);

        // Get all the customersList where createTime is greater than or equal to
        defaultCustomersFiltering(
            "createTime.greaterThanOrEqual=" + DEFAULT_CREATE_TIME,
            "createTime.greaterThanOrEqual=" + UPDATED_CREATE_TIME
        );
    }

    @Test
    @Transactional
    void getAllCustomersByCreateTimeIsLessThanOrEqualToSomething() throws Exception {
        // Initialize the database
        insertedCustomers = customersRepository.saveAndFlush(customers);

        // Get all the customersList where createTime is less than or equal to
        defaultCustomersFiltering("createTime.lessThanOrEqual=" + DEFAULT_CREATE_TIME, "createTime.lessThanOrEqual=" + SMALLER_CREATE_TIME);
    }

    @Test
    @Transactional
    void getAllCustomersByCreateTimeIsLessThanSomething() throws Exception {
        // Initialize the database
        insertedCustomers = customersRepository.saveAndFlush(customers);

        // Get all the customersList where createTime is less than
        defaultCustomersFiltering("createTime.lessThan=" + UPDATED_CREATE_TIME, "createTime.lessThan=" + DEFAULT_CREATE_TIME);
    }

    @Test
    @Transactional
    void getAllCustomersByCreateTimeIsGreaterThanSomething() throws Exception {
        // Initialize the database
        insertedCustomers = customersRepository.saveAndFlush(customers);

        // Get all the customersList where createTime is greater than
        defaultCustomersFiltering("createTime.greaterThan=" + SMALLER_CREATE_TIME, "createTime.greaterThan=" + DEFAULT_CREATE_TIME);
    }

    @Test
    @Transactional
    void getAllCustomersByLastUpdateTimeIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedCustomers = customersRepository.saveAndFlush(customers);

        // Get all the customersList where lastUpdateTime equals to
        defaultCustomersFiltering("lastUpdateTime.equals=" + DEFAULT_LAST_UPDATE_TIME, "lastUpdateTime.equals=" + UPDATED_LAST_UPDATE_TIME);
    }

    @Test
    @Transactional
    void getAllCustomersByLastUpdateTimeIsInShouldWork() throws Exception {
        // Initialize the database
        insertedCustomers = customersRepository.saveAndFlush(customers);

        // Get all the customersList where lastUpdateTime in
        defaultCustomersFiltering(
            "lastUpdateTime.in=" + DEFAULT_LAST_UPDATE_TIME + "," + UPDATED_LAST_UPDATE_TIME,
            "lastUpdateTime.in=" + UPDATED_LAST_UPDATE_TIME
        );
    }

    @Test
    @Transactional
    void getAllCustomersByLastUpdateTimeIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedCustomers = customersRepository.saveAndFlush(customers);

        // Get all the customersList where lastUpdateTime is not null
        defaultCustomersFiltering("lastUpdateTime.specified=true", "lastUpdateTime.specified=false");
    }

    @Test
    @Transactional
    void getAllCustomersByLastUpdateTimeIsGreaterThanOrEqualToSomething() throws Exception {
        // Initialize the database
        insertedCustomers = customersRepository.saveAndFlush(customers);

        // Get all the customersList where lastUpdateTime is greater than or equal to
        defaultCustomersFiltering(
            "lastUpdateTime.greaterThanOrEqual=" + DEFAULT_LAST_UPDATE_TIME,
            "lastUpdateTime.greaterThanOrEqual=" + UPDATED_LAST_UPDATE_TIME
        );
    }

    @Test
    @Transactional
    void getAllCustomersByLastUpdateTimeIsLessThanOrEqualToSomething() throws Exception {
        // Initialize the database
        insertedCustomers = customersRepository.saveAndFlush(customers);

        // Get all the customersList where lastUpdateTime is less than or equal to
        defaultCustomersFiltering(
            "lastUpdateTime.lessThanOrEqual=" + DEFAULT_LAST_UPDATE_TIME,
            "lastUpdateTime.lessThanOrEqual=" + SMALLER_LAST_UPDATE_TIME
        );
    }

    @Test
    @Transactional
    void getAllCustomersByLastUpdateTimeIsLessThanSomething() throws Exception {
        // Initialize the database
        insertedCustomers = customersRepository.saveAndFlush(customers);

        // Get all the customersList where lastUpdateTime is less than
        defaultCustomersFiltering(
            "lastUpdateTime.lessThan=" + UPDATED_LAST_UPDATE_TIME,
            "lastUpdateTime.lessThan=" + DEFAULT_LAST_UPDATE_TIME
        );
    }

    @Test
    @Transactional
    void getAllCustomersByLastUpdateTimeIsGreaterThanSomething() throws Exception {
        // Initialize the database
        insertedCustomers = customersRepository.saveAndFlush(customers);

        // Get all the customersList where lastUpdateTime is greater than
        defaultCustomersFiltering(
            "lastUpdateTime.greaterThan=" + SMALLER_LAST_UPDATE_TIME,
            "lastUpdateTime.greaterThan=" + DEFAULT_LAST_UPDATE_TIME
        );
    }

    private void defaultCustomersFiltering(String shouldBeFound, String shouldNotBeFound) throws Exception {
        defaultCustomersShouldBeFound(shouldBeFound);
        defaultCustomersShouldNotBeFound(shouldNotBeFound);
    }

    /**
     * Executes the search, and checks that the default entity is returned.
     */
    private void defaultCustomersShouldBeFound(String filter) throws Exception {
        restCustomersMockMvc
            .perform(get(ENTITY_API_URL + "?sort=customerId,desc&" + filter))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(jsonPath("$.[*].customerId").value(hasItem(customers.getCustomerId().intValue())))
            .andExpect(jsonPath("$.[*].firstName").value(hasItem(DEFAULT_FIRST_NAME)))
            .andExpect(jsonPath("$.[*].lastName").value(hasItem(DEFAULT_LAST_NAME)))
            .andExpect(jsonPath("$.[*].middleName").value(hasItem(DEFAULT_MIDDLE_NAME)))
            .andExpect(jsonPath("$.[*].sex").value(hasItem(DEFAULT_SEX.toString())))
            .andExpect(jsonPath("$.[*].birthday").value(hasItem(DEFAULT_BIRTHDAY.toString())))
            .andExpect(jsonPath("$.[*].createTime").value(hasItem(sameInstant(DEFAULT_CREATE_TIME))))
            .andExpect(jsonPath("$.[*].lastUpdateTime").value(hasItem(sameInstant(DEFAULT_LAST_UPDATE_TIME))));

        // Check, that the count call also returns 1
        restCustomersMockMvc
            .perform(get(ENTITY_API_URL + "/count?sort=customerId,desc&" + filter))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(content().string("1"));
    }

    /**
     * Executes the search, and checks that the default entity is not returned.
     */
    private void defaultCustomersShouldNotBeFound(String filter) throws Exception {
        restCustomersMockMvc
            .perform(get(ENTITY_API_URL + "?sort=customerId,desc&" + filter))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(jsonPath("$").isArray())
            .andExpect(jsonPath("$").isEmpty());

        // Check, that the count call also returns 0
        restCustomersMockMvc
            .perform(get(ENTITY_API_URL + "/count?sort=customerId,desc&" + filter))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(content().string("0"));
    }

    @Test
    @Transactional
    void getNonExistingCustomers() throws Exception {
        // Get the customers
        restCustomersMockMvc.perform(get(ENTITY_API_URL_ID, Long.MAX_VALUE)).andExpect(status().isNotFound());
    }

    @Test
    @Transactional
    void putExistingCustomers() throws Exception {
        // Initialize the database
        insertedCustomers = customersRepository.saveAndFlush(customers);

        long databaseSizeBeforeUpdate = getRepositoryCount();

        // Update the customers
        Customers updatedCustomers = customersRepository.findById(customers.getCustomerId()).orElseThrow();
        // Disconnect from session so that the updates on updatedCustomers are not directly saved in db
        em.detach(updatedCustomers);
        updatedCustomers
            .firstName(UPDATED_FIRST_NAME)
            .lastName(UPDATED_LAST_NAME)
            .middleName(UPDATED_MIDDLE_NAME)
            .sex(UPDATED_SEX)
            .birthday(UPDATED_BIRTHDAY)
            .createTime(UPDATED_CREATE_TIME)
            .lastUpdateTime(UPDATED_LAST_UPDATE_TIME);
        CustomersDTO customersDTO = customersMapper.toDto(updatedCustomers);

        restCustomersMockMvc
            .perform(
                put(ENTITY_API_URL_ID, customersDTO.getCustomerId())
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(om.writeValueAsBytes(customersDTO))
            )
            .andExpect(status().isOk());

        // Validate the Customers in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
        assertPersistedCustomersToMatchAllProperties(updatedCustomers);
    }

    @Test
    @Transactional
    void putNonExistingCustomers() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        customers.setCustomerId(longCount.incrementAndGet());

        // Create the Customers
        CustomersDTO customersDTO = customersMapper.toDto(customers);

        // If the entity doesn't have an ID, it will throw BadRequestAlertException
        restCustomersMockMvc
            .perform(
                put(ENTITY_API_URL_ID, customersDTO.getCustomerId())
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(om.writeValueAsBytes(customersDTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the Customers in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void putWithIdMismatchCustomers() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        customers.setCustomerId(longCount.incrementAndGet());

        // Create the Customers
        CustomersDTO customersDTO = customersMapper.toDto(customers);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restCustomersMockMvc
            .perform(
                put(ENTITY_API_URL_ID, longCount.incrementAndGet())
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(om.writeValueAsBytes(customersDTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the Customers in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void putWithMissingIdPathParamCustomers() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        customers.setCustomerId(longCount.incrementAndGet());

        // Create the Customers
        CustomersDTO customersDTO = customersMapper.toDto(customers);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restCustomersMockMvc
            .perform(put(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(customersDTO)))
            .andExpect(status().isMethodNotAllowed());

        // Validate the Customers in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void partialUpdateCustomersWithPatch() throws Exception {
        // Initialize the database
        insertedCustomers = customersRepository.saveAndFlush(customers);

        long databaseSizeBeforeUpdate = getRepositoryCount();

        // Update the customers using partial update
        Customers partialUpdatedCustomers = new Customers();
        partialUpdatedCustomers.setCustomerId(customers.getCustomerId());

        partialUpdatedCustomers
            .middleName(UPDATED_MIDDLE_NAME)
            .sex(UPDATED_SEX)
            .birthday(UPDATED_BIRTHDAY)
            .lastUpdateTime(UPDATED_LAST_UPDATE_TIME);

        restCustomersMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, partialUpdatedCustomers.getCustomerId())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(partialUpdatedCustomers))
            )
            .andExpect(status().isOk());

        // Validate the Customers in the database

        assertSameRepositoryCount(databaseSizeBeforeUpdate);
        assertCustomersUpdatableFieldsEquals(
            createUpdateProxyForBean(partialUpdatedCustomers, customers),
            getPersistedCustomers(customers)
        );
    }

    @Test
    @Transactional
    void fullUpdateCustomersWithPatch() throws Exception {
        // Initialize the database
        insertedCustomers = customersRepository.saveAndFlush(customers);

        long databaseSizeBeforeUpdate = getRepositoryCount();

        // Update the customers using partial update
        Customers partialUpdatedCustomers = new Customers();
        partialUpdatedCustomers.setCustomerId(customers.getCustomerId());

        partialUpdatedCustomers
            .firstName(UPDATED_FIRST_NAME)
            .lastName(UPDATED_LAST_NAME)
            .middleName(UPDATED_MIDDLE_NAME)
            .sex(UPDATED_SEX)
            .birthday(UPDATED_BIRTHDAY)
            .createTime(UPDATED_CREATE_TIME)
            .lastUpdateTime(UPDATED_LAST_UPDATE_TIME);

        restCustomersMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, partialUpdatedCustomers.getCustomerId())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(partialUpdatedCustomers))
            )
            .andExpect(status().isOk());

        // Validate the Customers in the database

        assertSameRepositoryCount(databaseSizeBeforeUpdate);
        assertCustomersUpdatableFieldsEquals(partialUpdatedCustomers, getPersistedCustomers(partialUpdatedCustomers));
    }

    @Test
    @Transactional
    void patchNonExistingCustomers() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        customers.setCustomerId(longCount.incrementAndGet());

        // Create the Customers
        CustomersDTO customersDTO = customersMapper.toDto(customers);

        // If the entity doesn't have an ID, it will throw BadRequestAlertException
        restCustomersMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, customersDTO.getCustomerId())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(customersDTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the Customers in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void patchWithIdMismatchCustomers() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        customers.setCustomerId(longCount.incrementAndGet());

        // Create the Customers
        CustomersDTO customersDTO = customersMapper.toDto(customers);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restCustomersMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, longCount.incrementAndGet())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(customersDTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the Customers in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void patchWithMissingIdPathParamCustomers() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        customers.setCustomerId(longCount.incrementAndGet());

        // Create the Customers
        CustomersDTO customersDTO = customersMapper.toDto(customers);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restCustomersMockMvc
            .perform(patch(ENTITY_API_URL).contentType("application/merge-patch+json").content(om.writeValueAsBytes(customersDTO)))
            .andExpect(status().isMethodNotAllowed());

        // Validate the Customers in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void deleteCustomers() throws Exception {
        // Initialize the database
        insertedCustomers = customersRepository.saveAndFlush(customers);

        long databaseSizeBeforeDelete = getRepositoryCount();

        // Delete the customers
        restCustomersMockMvc
            .perform(delete(ENTITY_API_URL_ID, customers.getCustomerId()).accept(MediaType.APPLICATION_JSON))
            .andExpect(status().isNoContent());

        // Validate the database contains one less item
        assertDecrementedRepositoryCount(databaseSizeBeforeDelete);
    }

    protected long getRepositoryCount() {
        return customersRepository.count();
    }

    protected void assertIncrementedRepositoryCount(long countBefore) {
        assertThat(countBefore + 1).isEqualTo(getRepositoryCount());
    }

    protected void assertDecrementedRepositoryCount(long countBefore) {
        assertThat(countBefore - 1).isEqualTo(getRepositoryCount());
    }

    protected void assertSameRepositoryCount(long countBefore) {
        assertThat(countBefore).isEqualTo(getRepositoryCount());
    }

    protected Customers getPersistedCustomers(Customers customers) {
        return customersRepository.findById(customers.getCustomerId()).orElseThrow();
    }

    protected void assertPersistedCustomersToMatchAllProperties(Customers expectedCustomers) {
        assertCustomersAllPropertiesEquals(expectedCustomers, getPersistedCustomers(expectedCustomers));
    }

    protected void assertPersistedCustomersToMatchUpdatableProperties(Customers expectedCustomers) {
        assertCustomersAllUpdatablePropertiesEquals(expectedCustomers, getPersistedCustomers(expectedCustomers));
    }
}
