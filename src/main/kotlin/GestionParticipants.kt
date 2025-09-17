import java.util.Collections

class GestionParticipants private constructor() {
    // Set pour stocker les pseudos (garantit l'unicité)
    private val participants: MutableSet<String> = mutableSetOf()

    companion object {
        // Instance unique (singleton)
        private val instance = GestionParticipants()

        // Méthode pour accéder à l'instance
        fun getInstance(): GestionParticipants {
            return instance
        }
    }

    // Ajouter un participant
    fun ajouterParticipant(pseudo: String): Boolean {
        return participants.add(pseudo)
    }

    // Vérifier si un participant est inscrit
    fun estInscrit(pseudo: String): Boolean {
        return participants.contains(pseudo)
    }

    // Obtenir la liste triée des participants
    fun obtenirListeTriee(): List<String> {
        return participants.sorted()
    }

    // Verrouiller les inscriptions (rendre la collection immuable)
    fun verrouillerInscriptions() {
        // Transformation en Set immuable
        Collections.unmodifiableSet(participants)
    }

    // Afficher tous les participants
    fun afficherParticipants() {
        println("Liste des participants (${participants.size}) :")
        obtenirListeTriee().forEach { println("- $it") }
    }
}