fun main() {
    // Récupérer l'instance unique du gestionnaire
    val gestionnaire = GestionParticipants.getInstance()

    // Phase 1: Ajout des participants (avec certains doublons)
    println("=== PHASE D'INSCRIPTION ===")

    val pseudos = listOf("GameMaster", "ProGamer", "NoobSlayer", "GameMaster", "ElitePlayer", "ProGamer", "DarkKnight")

    pseudos.forEach { pseudo ->
        if (gestionnaire.ajouterParticipant(pseudo)) {
            println("✅ $pseudo a été inscrit avec succès.")
        } else {
            println("❌ $pseudo n'a pas pu être inscrit (déjà présent).")
        }
    }

    // Phase 2: Affichage de la liste triée
    println("\n=== LISTE DES PARTICIPANTS ===")
    gestionnaire.afficherParticipants()

    // Phase 3: Vérification de présence
    println("\n=== VÉRIFICATIONS ===")
    val aVerifier = listOf("ProGamer", "UnknownPlayer", "DarkKnight")

    aVerifier.forEach { pseudo ->
        if (gestionnaire.estInscrit(pseudo)) {
            println("✅ $pseudo est bien inscrit.")
        } else {
            println("❌ $pseudo n'est pas inscrit.")
        }
    }

    // Phase 4: Verrouillage des inscriptions
    println("\n=== VERROUILLAGE ===")
    gestionnaire.verrouillerInscriptions()
    println("Les inscriptions sont maintenant verrouillées. Aucun ajout n'est plus possible.")

    // Tentative d'ajout après verrouillage (ne fonctionnera pas)
    if (gestionnaire.ajouterParticipant("NouveauJoueur")) {
        println("✅ NouveauJoueur a été inscrit avec succès.")
    } else {
        println("❌ Impossible d'ajouter NouveauJoueur (inscriptions verrouillées).")
    }
}