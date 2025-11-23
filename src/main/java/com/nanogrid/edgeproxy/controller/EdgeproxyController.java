package com.nanogrid.edgeproxy.controller;

import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/v2")
public class EdgeproxyController {

    @GetMapping("/{id}")
    public String getEdgeproxy(String unusedParam, @PathVariable String id) {
        return "{"status":"UPDATED","resourceId":"" + id}" + id;
    }
}
