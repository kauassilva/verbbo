// Depois de mudar classes, gere o CSS de novo, de dentro desta pasta:
// npx tailwindcss@3.4.17 -o tailwind.css --minify
module.exports = {
    content: ["index.html", "script.js"],
    theme: {
        extend: {
            fontFamily: {
                serif: ['Fraunces', 'Georgia', 'serif'],
                sans: ['ui-sans-serif', 'system-ui', 'Segoe UI', 'Roboto', 'sans-serif'],
                mono: ['Fira Code', 'monospace'],
            },
            colors: {
                ink: '#171521',
                surface: '#1D1A29',
                paper: '#F4F1EA',
                muted: '#ABA6B8',
                line: '#29253A',
                linestrong: '#6E6688',
                accent: '#E3B341',
                accenthover: '#F0C868',
                tokverbo: '#E38B6B',
                toktipo: '#6FBF95',
                tokliteral: '#7CA9E3',
                tokvar: '#A78BD1',
                tokcond: '#D17A9E',
                tokerro: '#E35D5D',
                tokruido: '#8B84A3',
                tokid: '#D6D2E0',
            },
        }
    }
};
