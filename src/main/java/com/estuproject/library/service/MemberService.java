package com.estuproject.library.service;

import com.estuproject.library.model.Member;
import com.estuproject.library.repository.LibraryRepository;

import java.util.List;

public class MemberService {

    private final LibraryRepository libraryRepository;

    public MemberService(LibraryRepository libraryRepository) {
        this.libraryRepository = libraryRepository;
    }

    public List<Member> getAllMembers() {
        return libraryRepository.findAllMembers();
    }

    public boolean hasAnyMember() {
        return libraryRepository.hasAnyMember();
    }
}