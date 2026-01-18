package ait._1.shop.controller;
import ait._1.shop.model.dto.ProductDTO;
import ait._1.shop.service.interfaces.ProductService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.web.bind.annotation.*;

import java.math.BigDecimal;
import java.util.List;

@RestController
@RequestMapping("/products")
public class ProductController {

    private final ProductService service;

    public ProductController(ProductService service) {
        this.service = service;
    }

    @Operation(summary = "Create productDTO", description = "Add new productDTO.", tags = { "Product" })
    @ApiResponses(value = { @ApiResponse(responseCode = "200", description = "successful operation",
            content = { @Content(mediaType = "application/json", schema = @Schema(implementation = ProductDTO.class)),
                    @Content(mediaType = "application/xml", schema = @Schema(implementation = ProductDTO.class)) }) })
    @PostMapping
    public ProductDTO saveProduct(@RequestBody ProductDTO productDTO){
        return service.saveProduct(productDTO);
    }

    @Operation(summary = "Get product by id", description = "Get product by id", tags = { "Product" })
    @ApiResponses(value = { @ApiResponse(responseCode = "200", description = "successful operation",
            content = { @Content(mediaType = "application/json", schema = @Schema(implementation = ProductDTO.class)),
                    @Content(mediaType = "application/xml", schema = @Schema(implementation = ProductDTO.class)) }),
    @ApiResponse(responseCode = "400", description = "Invalid ip supplied", content = @Content),
    @ApiResponse(responseCode = "404", description = "Product not found", content = @Content)
    })
    @GetMapping("/{id}")
    public ProductDTO getById(
            @Parameter(description = "The id that needs to be fetched.", required = true)
            @PathVariable Long id){
        return service.getById(id);
    }

    @GetMapping
    public List<ProductDTO> getAll(){
        return service.getAllActiveProducts();
    }


    @PutMapping("/{id}")
    public ProductDTO update (@PathVariable Long id, @RequestBody ProductDTO productDTO){
       return service.update(id, productDTO);
    }

    @DeleteMapping("/{productId}")
    public ProductDTO remove(@PathVariable("productId") Long id){
        return service.deleteById(id);
    }

    @DeleteMapping("/by-title")
    public ProductDTO removeByTitle(@RequestParam String title){
        return service.deleteByTitle(title);
    }

    @PutMapping("/restore/{id}")
    public ProductDTO restoreById(@PathVariable Long id){
        return service.restoreProductById(id);
    }

    @GetMapping("/count")
    public long getProductCount(){
        return service.getProductCount();
    }

    @GetMapping("/total-price")
    public BigDecimal getTotalPrice(){
        return  service.getTotalPrice();
    }

    @GetMapping("/average-price")
    public BigDecimal getAveragePrice(){
        return service.getAveragePrice();
    }

//    @ExceptionHandler(ProductNotFoundException.class)
//    public ResponseEntity<String> handleException(ProductNotFoundException e){
//        return new ResponseEntity<>(e.getMessage(), HttpStatus.NOT_FOUND);
//    }

//    @ExceptionHandler(ProductNotFoundException.class)
//    @ResponseStatus(HttpStatus.NOT_FOUND)
//    public String handleException(ProductNotFoundException e){
//        return e.getMessage();
//    }

//    @ExceptionHandler(ProductNotFoundException.class)
//    @ResponseStatus(HttpStatus.NOT_FOUND)
//    public Response handleException(ProductNotFoundException e){
//        return new Response(e.getMessage());
//    }
//public static void main(String[] args) {
//    BCryptPasswordEncoder encoder = new BCryptPasswordEncoder();
//    String encodedPassword = encoder.encode("111");
//    System.out.println(encodedPassword);
//}

}
