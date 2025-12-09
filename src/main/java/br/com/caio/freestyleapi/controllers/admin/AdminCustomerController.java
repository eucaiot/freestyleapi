package br.com.caio.freestyleapi.controllers.admin;

import br.com.caio.freestyleapi.domain.Customer;
import br.com.caio.freestyleapi.dtos.BaseResponse;
import br.com.caio.freestyleapi.dtos.customer.CreatedCustomerResponse;
import br.com.caio.freestyleapi.dtos.customer.DeleteCustomerRequest;
import br.com.caio.freestyleapi.dtos.customer.UpdateCustomerRequest;
import br.com.caio.freestyleapi.dtos.PaginationResponse;
import br.com.caio.freestyleapi.exceptions.CustomerException;
import br.com.caio.freestyleapi.mappers.CustomerMapper;
import br.com.caio.freestyleapi.services.CustomerService;
import jakarta.validation.Valid;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.PositiveOrZero;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/admin/customer")
public class AdminCustomerController {

    private final CustomerService customerService;

    public AdminCustomerController(CustomerService customerService) {
        this.customerService = customerService;
    }

    @GetMapping("/getCustomerById")
    public ResponseEntity<CreatedCustomerResponse> getCustomerById(@RequestParam Long id) throws CustomerException {
        Customer customer = customerService.getCustomer(id);

        var dto = CustomerMapper.toCreateCustomerResponseDto(customer);
        return ResponseEntity.ok(dto);
    }


    @PostMapping("/updateCustomer")
    public ResponseEntity<CreatedCustomerResponse> updateCustomer(@Valid @RequestBody UpdateCustomerRequest body) throws CustomerException {
        var result = customerService.updateCustomer(
                body.id(),
                body.phone(),
                body.address()
        );
        var dto = CustomerMapper.toCreateCustomerResponseDto(result);
        return ResponseEntity.ok(dto);
    }

    @PostMapping("/deleteCustomer")
    public ResponseEntity<?> deleteCustomer(@Valid @RequestBody DeleteCustomerRequest body) {
        customerService.deleteCustomer(body.id());
        return ResponseEntity.ok("Customer Deleted");
    }

    @GetMapping("/listCustomers")
    public ResponseEntity<?> listCustomers(
            @RequestParam(defaultValue = "0") @PositiveOrZero int pageNumber,
            @RequestParam(defaultValue = "10") @Positive int pageSize) {

        var result = customerService.listCustomers(pageNumber, pageSize);
        var dto = CustomerMapper.toCreateCustomerResponseDtoList(result.getContent());
        var response = new BaseResponse<>(dto, new PaginationResponse(result));
        return ResponseEntity.ok(response);
    }

}
