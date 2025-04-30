import {React, useState, useEffect } from "react"
import CustomerServiceAPI  from "../shared/services/CustomerService"
import { Link } from "react-router"

export const CustomersPage = () => {
    const [customers, setCustomers] = useState([])
    const [loaded, setLoaded] = useState(false)
    const [error, setError] = useState(false)

    useEffect(()=>{
        CustomerServiceAPI.getAllCustomers()
            .then( res => {
                setCustomers(res.data)
                setLoaded(true)
                setError(false)
            })
            .catch(err => {
                setError(true)
            })
    }, [loaded])
    const listItems = customers.map((d) => <li key={d.customerId}><Link to={"/app/customers/" + d.customerId}>{d.firstName} {d.lastName}</Link></li>);

    return (
      <div>
        <p>Customer Info here ...</p>
        <ul>
            {listItems }
        </ul>
      </div>
    );
}

