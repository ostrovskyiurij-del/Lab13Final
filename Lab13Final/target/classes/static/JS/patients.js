document.addEventListener("DOMContentLoaded", function () {
    const modal = document.getElementById("deleteModal");
    modal.addEventListener("show.bs.modal", function (event) {
        const button = event.relatedTarget;
        const patientId = button.getAttribute("data-id");
        const form = document.getElementById("deleteForm");
        form.action = "/" + patientId;
    });
});