package com.example.demo.controller;

import java.io.IOException;
import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;

import com.example.demo.beans.Product;
import com.example.demo.service.ProductService;

@RestController
@RequestMapping("/products")
@CrossOrigin(origins = "http://localhost:3000")
public class ProductController {

	@Autowired
	ProductService productService;
	
	@GetMapping("/getall")
	public List <Product> getAllProducts(){
		return productService.getAllProducts();
	}
	
	@GetMapping("/getproductbyid{id}")
	public Product getProduct(@PathVariable("id") Integer id)
	{
		return productService.getProduct(id);
	}
	

	@PostMapping("/addproduct")
	public ResponseEntity<?> addProduct(@RequestParam("image") MultipartFile image,
	        @RequestParam("name") String name, @RequestParam("price") String priceStr,
	        @RequestParam("category") String category, @RequestParam("description") String description,
	        @RequestParam("stock") String stockStr, @RequestParam("reviews") String reviewsStr,
	        @RequestParam("stars") String starsStr, @RequestParam("brand") String brand,
	        @RequestParam("imagelink") String imagelink, @RequestParam("featured") boolean featured) {
	    // Convert string parameters to their respective types
	    Integer price = Integer.parseInt(priceStr);
	    Integer stock = Integer.parseInt(stockStr);
	    Integer reviews = Integer.parseInt(reviewsStr);
	    Float stars = Float.parseFloat(starsStr);

	    Product product = new Product();
	    product.setName(name);
	    product.setPrice(price);
	    product.setCategory(category);
	    product.setDescription(description);
	    product.setStock(stock);
	    product.setReviews(reviews);
	    product.setStars(stars);
	    product.setBrand(brand);
	    product.setFeatured(featured);
	    product.setImagelink(imagelink);

	    try {
	        product.setImage(image.getBytes());
	    } catch (IOException e) {
	        e.printStackTrace();
	    
	    }

	    // Save the product to the database or perform other operations as needed
	    productService.addProduct(product);

	    // Return a success response
	    return ResponseEntity.ok("Product added successfully");
	}



	
	
	@DeleteMapping("/deleteProduct/{id}")
    public void deleteProduct(@PathVariable("id") Integer id) {
		productService.deleteProduct(id);
    }
	
	
	@PutMapping("/{id}")
    public ResponseEntity<?> updateProduct(@PathVariable("id") Integer id,
            @RequestParam(value = "image", required = false) MultipartFile image,
            @RequestParam(value = "name", required = false) String name,
            @RequestParam(value = "imagelink", required = false) String imagelink,
            @RequestParam(value = "price", required = false) String priceStr,
            @RequestParam(value = "category", required = false) String category,
            @RequestParam(value = "description", required = false) String description,
            @RequestParam(value = "stock", required = false) String stockStr,
            @RequestParam(value = "reviews", required = false) String reviewsStr,
            @RequestParam(value = "stars", required = false) String starsStr,
            @RequestParam(value = "brand", required = false) String brand,
            @RequestParam(value = "featured", required = false) boolean featured){
        // Check if the user exists
    	
    	Integer price = Integer.parseInt(priceStr);
 	    Integer stock = Integer.parseInt(stockStr);
 	    Integer reviews = Integer.parseInt(reviewsStr);
 	    Float stars = Float.parseFloat(starsStr);
 	    
 	    
        Product existingProduct = productService.getProduct(id);
        if (existingProduct == null) {
            return ResponseEntity.notFound().build();
        }

        // Update user fields if provided
        if (name != null) {
        	existingProduct.setName(name);
        }
        if (imagelink != null) {
        	existingProduct.setImagelink(imagelink);
        }
        if (price != null) {
        	existingProduct.setPrice(price);
        }
        if (category != null) {
        	existingProduct.setCategory(category);
        }
        if (description != null) {
        	existingProduct.setDescription(description);
        }
        if (stock != null) {
        	existingProduct.setStock(stock);
        }
        if (reviews != null) {
        	existingProduct.setReviews(reviews);
        }
        if (stars != null) {
        	existingProduct.setStars(stars);
        }
        if (brand != null) {
        	existingProduct.setBrand(brand);
        }
        
            existingProduct.setFeatured(featured);
        
        if (image != null) {
            try {
            	existingProduct.setImage(image.getBytes());
            } catch (IOException e) {
                // Handle the exception appropriately
                e.printStackTrace();
                return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body("Error updating user photo");
            }
        }

        // Save the updated user
        Product updateProduct = productService.updateProduct(existingProduct);
        return ResponseEntity.ok(updateProduct);
    }


	
	@PutMapping("updateQuantity/{id}")
	public ResponseEntity<String> updateProductQuantity(@PathVariable("id") Integer id, @RequestBody Map<String, Integer> request) {
	    Integer stock = request.get("stock");
	    Product existingProduct = productService.getProduct(id);
	    if (existingProduct != null) {
	        existingProduct.setStock(stock); // Update only the quantity
	        productService.updateProduct(existingProduct);
	        return ResponseEntity.ok("Product quantity updated successfully");
	    } else {
	        return ResponseEntity.notFound().build();
	    }
	}
	
	
	 @GetMapping("/getbycategory/{category}")
	    public List<Product> getProductsByCategory(@PathVariable("category") String category) {
	        return productService.getProductsByCategory(category);
	    }

	

}