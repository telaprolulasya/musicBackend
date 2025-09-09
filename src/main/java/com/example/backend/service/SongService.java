package com.example.backend.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.backend.model.Song;
import com.example.backend.repository.SongRepository;
import java.util.List;
@Service
public class SongService {
	@Autowired
    private SongRepository songRepository;

    public Song save(Song song) {
        return songRepository.save(song);
    }

    public List<Song> getAll() {
        return songRepository.findAll();
    }
}
