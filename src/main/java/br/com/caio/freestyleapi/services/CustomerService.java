package br.com.caio.freestyleapi.services;

import br.com.caio.freestyleapi.domain.Customer;
import br.com.caio.freestyleapi.domain.User;
import br.com.caio.freestyleapi.dtos.customer.CreateCustomerRequest;
import br.com.caio.freestyleapi.exceptions.CustomerException;
import br.com.caio.freestyleapi.exceptions.UserException;
import br.com.caio.freestyleapi.repository.CustomerRepository;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;

@Service
public class CustomerService {

    private final CustomerRepository customerRepository;
    private final UserService userService;

    public CustomerService(CustomerRepository customerRepository, UserService userService) {
        this.customerRepository = customerRepository;
        this.userService = userService;
    }

    public Customer registerCustomer(CreateCustomerRequest customerDto) throws UserException {
        if (userService.exists(customerDto.email())) {
            throw new UserException("User already exists", HttpStatus.CONFLICT.value());
        }

        User user = new User(customerDto.name(), customerDto.email(), customerDto.password());

        User savedUser = userService.save(user);

        Customer customer = new Customer();
        customer.setPhone(customerDto.phone());
        customer.setAddress(customerDto.address());
        customer.setUser(savedUser);
        return customerRepository.save(customer);
    }

    public Customer updateCustomer(Long id, String phone, String address) throws CustomerException {
        Customer customer = getCustomer(id);

        if (phone != null) customer.setPhone(phone);
        if (address != null) customer.setAddress(address);

        return customerRepository.save(customer);
    }

    public Customer getCustomer(Long customerId) throws CustomerException {
        return customerRepository.findById(customerId)
                .orElseThrow(() -> new CustomerException("Customer not found", HttpStatus.NOT_FOUND.value()));
    }

    public void deleteCustomer(Long customerId) {
        customerRepository.deleteById(customerId);
    }

    public Page<Customer> listCustomers(int page, int limit) {
        PageRequest pageRequest = PageRequest.of(page, limit);
        return customerRepository.findAll(pageRequest);
    }
}

