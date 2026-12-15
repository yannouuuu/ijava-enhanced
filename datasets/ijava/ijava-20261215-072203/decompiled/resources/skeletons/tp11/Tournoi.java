class Tournoi extends Program {

    void test_newJoueuse() {
        Joueuse ada = newJoueuse("Ada");
        assertEquals("Ada", ada.nom);
        assertTrue(ada.parties == null);
    }


    Joueuse newJoueuse(String nom) {
        return null;
    }


    void test_toString_Joueuse() {
        assertEquals("Alan", toString(newJoueuse("Alan")));
        assertEquals("Ada", toString(newJoueuse("Ada")));
    }


    String toString(Joueuse j) {
        return "";
    }


    void algorithm() {
    }

    
}