package com.nanogrid.edgeproxy.controller;

import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/v2")
public class EdgeproxyController {

    @GetMapping("/{id}")
    public String getEdgeproxy(@PathVariable String id) {
        return "{"broken":true,"id":"" + id + ""}";
    }
}
