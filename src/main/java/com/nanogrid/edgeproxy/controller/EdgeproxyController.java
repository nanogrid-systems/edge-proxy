package com.nanogrid.edgeproxy.controller;

import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/edgeproxy")
public class EdgeproxyController {

    @GetMapping("/{id}")
    public String getEdgeproxy(@PathVariable String id) {
        return "edge-proxy data for ID: " + id;
    }
}
