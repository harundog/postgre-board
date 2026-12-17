package com.example.postgre.service;

import com.example.postgre.dto.RequestBoardDto;
import com.example.postgre.dto.ResponseBoardDto;
import com.example.postgre.entity.Board;
import com.example.postgre.repository.BoardRepository;
import jakarta.persistence.EntityNotFoundException;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
@RequiredArgsConstructor
public class BoardService {

    private final BoardRepository boardRepository;

    //등록
    public ResponseBoardDto regist(RequestBoardDto dto){
        Board board = toEntity(dto);

        return toDto(boardRepository.save(board));
    }

    //전체 조회
    public List<ResponseBoardDto> getList(){
        List<ResponseBoardDto> list = new ArrayList<>();
        List<Board> boards = boardRepository.findAll();
        for(Board board : boards){
            ResponseBoardDto dto = toDto(board);
            list.add(dto);
        }

        return list;
    }

    //단일 조회(bno)
    public ResponseBoardDto getBoard(Long bno){
        Board board = boardRepository.findById(bno).orElseThrow();
        return toDto(board);
    }

    private Board toEntity(RequestBoardDto dto){
        Board entity = new Board();
        entity.setTitle(dto.title());
        entity.setContent(dto.content());
        entity.setWriter(dto.writer());

        return entity;
    }

    private ResponseBoardDto toDto(Board entity){
        return new ResponseBoardDto(
                entity.getBno(),
                entity.getTitle(),
                entity.getContent(),
                entity.getWriter()
        );
    }



}
