package com.example.question3_restaurant_api.controller;

import com.example.question3_restaurant_api.model.MenuItem;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/api/menu")
public class MenuController {

    private List<MenuItem> menuItems = new ArrayList<>();

    public MenuController() {

        menuItems.add(new MenuItem(1L, "Spring Rolls",
                "Crispy vegetable spring rolls", 4.99,
                "Appetizer", true));

        menuItems.add(new MenuItem(2L, "Chicken Wings",
                "Spicy chicken wings", 5.99,
                "Appetizer", true));

        menuItems.add(new MenuItem(3L, "Beef Burger",
                "Grilled beef burger with cheese", 6.99,
                "Main Course", true));

        menuItems.add(new MenuItem(4L, "Margherita Pizza",
                "Classic tomato pizza", 10.99,
                "Main Course", true));

        menuItems.add(new MenuItem(5L, "Chocolate Cake",
                "Rich chocolate cake", 5.99,
                "Dessert", true));

        menuItems.add(new MenuItem(6L, "Ice Cream",
                "Vanilla ice cream", 3.99,
                "Dessert", false));

        menuItems.add(new MenuItem(7L, "Coffee",
                "Hot coffee", 2.99,
                "Beverage", true));

        menuItems.add(new MenuItem(8L, "Orange Juice",
                "Fresh orange juice", 4.49,
                "Beverage", true));
    }

    // GET /api/menu - Get all items
    @GetMapping
    public List<MenuItem> getAllMenuItems() {
        return menuItems;
    }

    // GET /api/menu/{id}
    @GetMapping("/{id}")
    public MenuItem getMenuItemById(@PathVariable Long id) {
        return menuItems.stream()
                .filter(item -> item.getId().equals(id))
                .findFirst()
                .orElse(null);
    }

    // GET /api/menu/category/{category}
    @GetMapping("/category/{category}")
    public List<MenuItem> getByCategory(@PathVariable String category) {
        return menuItems.stream()
                .filter(item -> item.getCategory().equalsIgnoreCase(category))
                .collect(Collectors.toList());
    }

    // GET /api/menu/available?available=true
    @GetMapping("/available")
    public List<MenuItem> getAvailableItems(@RequestParam boolean available) {
        return menuItems.stream()
                .filter(item -> item.isAvailable() == available)
                .collect(Collectors.toList());
    }

    // GET /api/menu/search?name=burger
    @GetMapping("/search")
    public List<MenuItem> searchByName(@RequestParam String name) {
        return menuItems.stream()
                .filter(item -> item.getName().toLowerCase()
                        .contains(name.toLowerCase()))
                .collect(Collectors.toList());
    }

    // POST /api/menu
    @PostMapping
    public MenuItem addMenuItem(@RequestBody MenuItem item) {
        menuItems.add(item);
        return item;
    }

    // PUT /api/menu/{id}/availability
    @PutMapping("/{id}/availability")
    public MenuItem toggleAvailability(@PathVariable Long id) {

        for (MenuItem item : menuItems) {
            if (item.getId().equals(id)) {
                item.setAvailable(!item.isAvailable());
                return item;
            }
        }
        return null;
    }

    // DELETE /api/menu/{id}
    @DeleteMapping("/{id}")
    public String deleteMenuItem(@PathVariable Long id) {

        boolean removed = menuItems.removeIf(item ->
                item.getId().equals(id));

        return removed ? "Menu item deleted successfully"
                       : "Menu item not found";
    }
}
