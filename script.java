
// =========================
// YAS SOCIAL HUB
// =========================

// Welcome message
console.log("Welcome to YAS Social Hub!");


// Select all social cards
const socialCards = document.querySelectorAll(".social-card");


// Add click interaction
socialCards.forEach((card) => {

    card.addEventListener("click", () => {

        const platform = card.querySelector("h3").textContent;

        console.log("Opening " + platform);

    });

});


// Footer year automatically updates
const footer = document.querySelector("footer p");

if (footer) {
    footer.textContent =
        `© ${new Date().getFullYear()} YAS. All rights reserved.`;
}
