package com.gkconnections.backend.controller;

import java.io.File;
import java.io.IOException;
import java.time.LocalDate;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;

import com.gkconnections.backend.model.Game;
import com.gkconnections.backend.repository.GameRepository;

@RestController
@RequestMapping("/api/games")
@CrossOrigin(origins = "*")
public class GameController {
    
    @Autowired
    private GameRepository gameRepository;

    @PostMapping("/create")
    public ResponseEntity<Game> createGame(
        @RequestParam String title0,
        @RequestParam String title1,
        @RequestParam String title2,
        @RequestParam String title3,
        @RequestParam("clue0-0") MultipartFile clue00,
        @RequestParam("clue0-1") MultipartFile clue01,
        @RequestParam("clue0-2") MultipartFile clue02,
        @RequestParam("clue0-3") MultipartFile clue03,
        @RequestParam("clue1-0") MultipartFile clue10,
        @RequestParam("clue1-1") MultipartFile clue11,
        @RequestParam("clue1-2") MultipartFile clue12,
        @RequestParam("clue1-3") MultipartFile clue13,
        @RequestParam("clue2-0") MultipartFile clue20,
        @RequestParam("clue2-1") MultipartFile clue21,
        @RequestParam("clue2-2") MultipartFile clue22,
        @RequestParam("clue2-3") MultipartFile clue23,
        @RequestParam("clue3-0") MultipartFile clue30,
        @RequestParam("clue3-1") MultipartFile clue31,
        @RequestParam("clue3-2") MultipartFile clue32,
        @RequestParam("clue3-3") MultipartFile clue33    
    ) throws IOException {





        // TODO: date to live
        LocalDate dateToGoLive = LocalDate.now();

        String baseDir = "games/";
        String gameFolder = baseDir + dateToGoLive.toString() + "/";
        File folder = new File(gameFolder);
        if (!folder.exists()) folder.mkdirs();

        // TODO: figure out a better way to do this yuckk
        String clue00Path = gameFolder + System.currentTimeMillis() + "-" + clue00.getOriginalFilename();
        clue00.transferTo(new File(clue00Path));

        String clue01Path = gameFolder + System.currentTimeMillis() + "-" + clue01.getOriginalFilename();
        clue01.transferTo(new File(clue01Path));

        String clue02Path = gameFolder + System.currentTimeMillis() + "-" + clue02.getOriginalFilename();
        clue02.transferTo(new File(clue02Path));

        String clue03Path = gameFolder + System.currentTimeMillis() + "-" + clue03.getOriginalFilename();
        clue03.transferTo(new File(clue03Path));

        String clue10Path = gameFolder + System.currentTimeMillis() + "-" + clue10.getOriginalFilename();
        clue10.transferTo(new File(clue10Path));

        String clue11Path = gameFolder + System.currentTimeMillis() + "-" + clue11.getOriginalFilename();
        clue11.transferTo(new File(clue11Path));

        String clue12Path = gameFolder + System.currentTimeMillis() + "-" + clue12.getOriginalFilename();
        clue12.transferTo(new File(clue12Path));

        String clue13Path = gameFolder + System.currentTimeMillis() + "-" + clue13.getOriginalFilename();
        clue13.transferTo(new File(clue13Path));

        String clue20Path = gameFolder + System.currentTimeMillis() + "-" + clue20.getOriginalFilename();
        clue20.transferTo(new File(clue20Path));

        String clue21Path = gameFolder + System.currentTimeMillis() + "-" + clue21.getOriginalFilename();
        clue21.transferTo(new File(clue21Path));

        String clue22Path = gameFolder + System.currentTimeMillis() + "-" + clue22.getOriginalFilename();
        clue22.transferTo(new File(clue22Path));

        String clue23Path = gameFolder + System.currentTimeMillis() + "-" + clue23.getOriginalFilename();
        clue23.transferTo(new File(clue23Path));

        String clue30Path = gameFolder + System.currentTimeMillis() + "-" + clue30.getOriginalFilename();
        clue30.transferTo(new File(clue30Path));

        String clue31Path = gameFolder + System.currentTimeMillis() + "-" + clue31.getOriginalFilename();
        clue31.transferTo(new File(clue31Path));

        String clue32Path = gameFolder + System.currentTimeMillis() + "-" + clue32.getOriginalFilename();
        clue32.transferTo(new File(clue32Path));

        String clue33Path = gameFolder + System.currentTimeMillis() + "-" + clue33.getOriginalFilename();
        clue33.transferTo(new File(clue33Path));


        Game game = new Game();
        game.setMovie1title(title0);
        game.setMovie2title(title1);
        game.setMovie3title(title2);
        game.setMovie4title(title3);
            
        game.setMovie1Clues(List.of(clue00Path, clue01Path, clue02Path, clue03Path));
        game.setMovie2Clues(List.of(clue10Path, clue11Path, clue12Path, clue13Path));
        game.setMovie3Clues(List.of(clue20Path, clue21Path, clue22Path, clue23Path));
        game.setMovie4Clues(List.of(clue30Path, clue31Path, clue32Path, clue33Path));

        gameRepository.save(game);

        return ResponseEntity.ok(game);

    }
}
