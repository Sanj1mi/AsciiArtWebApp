const saveTxtBtn = document.getElementById('saveTxtBtn');

saveTxtBtn.addEventListener('click', function() {
    const asciiArt = document.getElementById('asciiArt').textContent;
    const blob = new Blob([asciiArt], { type: 'text/plain' });
    const url = URL.createObjectURL(blob);
    const a = document.createElement('a');
    a.href = url;
    a.download = 'ascii_art.txt';
    document.body.appendChild(a);
    a.click();
    setTimeout(function() {
        document.body.removeChild(a);
        window.URL.revokeObjectURL(url);
    }, 0);
});

document.getElementById('imageInput').addEventListener('change', function (e) {
    const fileName = document.getElementById("fileName");
    const preview = document.getElementById("preview");

    if (this.files[0]) {
        fileName.textContent = this.files[0].name;

        const reader = new FileReader();
        reader.onload = function (event){
            preview.src = event.target.result;
            preview.style.display = 'block';
        }
        reader.readAsDataURL(this.files[0]);
    } else {
        fileName.textContent = 'No file selected';
        preview.style.display = 'none';
    }
})
async function convertToAscii() {
    const fileInput = document.getElementById("imageInput");
    const width = document.getElementById("width").value;
    const gradient = document.getElementById("gradient").value;
    const asciiArtElement = document.getElementById("asciiArt");
    const loadingElement = document.getElementById("loading");

    if (!fileInput.files[0]) {
        asciiArtElement.textContent = "Please select an image first (&-&)";
        asciiArtElement.style.color = "var(--error-color)";
        return;
    }
    // индиактор загрузки (окак)
    loadingElement.style.display = "block";
    asciiArtElement.textContent = "";
    asciiArtElement.style.color = "inherit";

    // какае-то форм дата... для отправки файла
    const formData = new FormData();
    formData.append("image", fileInput.files[0]);
    formData.append("width", width);
    formData.append("gradient", gradient);

    try {
        const response = await fetch("api/ascii-version-beta/convert", {
            method: "POST",
            body: formData,
        });

        if (!response.ok) {
            throw new Error("Failed to convert image (_-_)");
        }
        // получаем аски-арт и выводим
        const asciiArt = await response.text();
        asciiArtElement.textContent = asciiArt;
        saveTxtBtn.style.display = 'block'; // Показать кнопку после конвертации
    } catch (error) {
        console.error("Error:", error);
        asciiArtElement.textContent = "Error: " + error.message;
        asciiArtElement.style.color = "var(--error-color)";
        saveTxtBtn.style.display = 'none';
    } finally {
        loadingElement.style.display = "none";
    }
}