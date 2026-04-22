package org.docker.basics.controller;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.web.bind.annotation.*;

import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.*;
import java.util.List;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/names")
public class NamesController {


    @Value("${app.file.path}")
    private String filepath;

    @PostMapping
    public String addName(@RequestBody String name) throws IOException {

        File file = new File(filepath);

        // create directory if not exists
        file.getParentFile().mkdirs();

        try(FileWriter fw = new FileWriter(file, true)){
            fw.write(name+ System.lineSeparator());
        }

        return "Name added successfully";
    }

    @GetMapping
    public List<String> getNames() throws  IOException {
        Path path = Paths.get(filepath);

        if(!Files.exists(path)){
            return List.of();
        }
        return Files.readAllLines(path);
    }

    @DeleteMapping("/{name}")
    public String deleteName(@PathVariable String name) throws IOException {

        Path path = Paths.get(filepath);

        if(!Files.exists(path)){
            return "File does not exists";
        }

        List<String> updatedNames = Files.readAllLines(path)
                .stream()
                .map(String::trim)
                .filter(s -> !s.isEmpty())
                .filter(s -> !s.equalsIgnoreCase(name))
                .toList();

        Path tmp = Files.createTempFile(path.getParent(), "names-",".tmp");

        Files.write(tmp, updatedNames, StandardCharsets.UTF_8, StandardOpenOption.TRUNCATE_EXISTING);
        Files.move(tmp, path, StandardCopyOption.REPLACE_EXISTING, StandardCopyOption.ATOMIC_MOVE);

        return "Deleted successfully";

    }
}
