import {React, useState, useEffect} from "react"
import { useParams } from "react-router";
import CustomerServiceAPI  from "../shared/services/CustomerService"

export const OneCustomerPage = () => {
    const [customer, setCustomer] = useState([])
    let params = useParams()

    useEffect(() => {
        CustomerServiceAPI.getCustomerById(params.id)
            .then( res => {
               console.log(res.data);
               setCustomer(res.data) 
            })
            .catch( err => {
                
            })
    }, [params.id])
    return <div>Customer Info here ...
                <div>{customer.firstName} {customer.birthday}</div>
           </div>
}

