package com.uit.dao;

import com.uit.model.Etudiant;

public interface IEtudiantDao {
    Etudiant getEtudiantByCin(String cin);
    boolean addEtudiant(Etudiant etudiant);
    boolean deleteEtudiant(String cin);
}
