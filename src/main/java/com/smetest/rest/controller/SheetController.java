package com.smetest.rest.controller;

import com.smetest.rest.model.Sheet;
import com.smetest.rest.service.SheetService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Collection;

@RestController
@RequestMapping("/api/sheets")
public class SheetController {

    private final SheetService sheetService;

    public SheetController(SheetService sheetService) {
        this.sheetService = sheetService;
    }

    @GetMapping
    public Collection<Sheet> listSheets() {
        return sheetService.listSheets();
    }

    @PostMapping("/{name}")
    public ResponseEntity<Sheet> saveSheet(@PathVariable String name) {
        return ResponseEntity.ok(sheetService.saveSheet(name));
    }

    @PutMapping("/switch/{name}")
    public ResponseEntity<String> switchSheet(@PathVariable String name) {
        boolean success = sheetService.switchSheet(name);
        if (!success) {
            return ResponseEntity.badRequest().body("Sheet not found: " + name);
        }
        return ResponseEntity.ok("Switched to: " + name);
    }

    @GetMapping("/current")
    public ResponseEntity<Sheet> getCurrentSheet() {
        return ResponseEntity.ok(sheetService.getCurrentSheet());
    }
}
