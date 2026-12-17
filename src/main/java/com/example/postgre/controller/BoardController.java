package com.example.postgre.controller;

import com.example.postgre.dto.RequestBoardDto;
import com.example.postgre.dto.ResponseBoardDto;
import com.example.postgre.service.BoardService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import java.util.List;

@Controller
@RequiredArgsConstructor
public class BoardController {

    private final BoardService boardService;

    @RequestMapping("/")
    public String root(){

        return "index";
    }

    @RequestMapping("/regform")
    public String regform(){

        return "regform";
    }

    @RequestMapping("/regist")
    public String regist(RequestBoardDto boardDto, RedirectAttributes rttr){
        ResponseBoardDto dto = boardService.regist(boardDto);
        rttr.addFlashAttribute("dto", dto);
        return "redirect:/result";
    }

    @RequestMapping("/result")
    public String result(){
        return "result";
    }

    @RequestMapping("/list")
    public String list(Model model){
        List<ResponseBoardDto> list = boardService.getList();
        model.addAttribute("list", list);
        return "list";
    }
}
