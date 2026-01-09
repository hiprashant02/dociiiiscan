function applyMatrix(matrix) {
    // Extract matrix values
    var scaleX = matrix[0], skewY = matrix[1], transX = matrix[2];
    var skewX = matrix[3], scaleY = matrix[4], transY = matrix[5];

    // Adjust for device pixel ratio
    var dpr = window.devicePixelRatio || 1;
    scaleX /= dpr;
    scaleY /= dpr;
    transX /= dpr;
    transY /= dpr;

    // Construct CSS transform expression
    var transform = "matrix(" + [scaleX, skewY, skewX, scaleY, transX, transY].join(",") + ")";

    // Apply transform to body
    document.body.style.transform = transform;
}

function selectText(x, y) {
    // Get the element at the x, y position
    var element = document.elementFromPoint(x, y);

    // Create a new range
    var range = document.createRange();

    // Set the start and end of the range
    range.setStart(element.firstChild, 0);
    range.setEnd(element.firstChild, element.textContent.length);

    // Clear any existing selection and add the new range
    var selection = window.getSelection();
    selection.removeAllRanges();
    selection.addRange(range);
}

function generateHtmlContent(visionTextRectanglesSimplified, scaleX, scaleY, imgWidth, imgHeight, dbBitmapWidth, dbBitmapHeight, callback) {
    var updatedScale = 1.0;
    var containerDiv = document.getElementById("ocr_id");
    var htmlFragments = [];
    var currentDiv = document.createElement('div');
    containerDiv.appendChild(currentDiv);

    if (imgWidth > imgHeight) {
        updatedScale = imgWidth / dbBitmapWidth;
    } else {
        updatedScale = imgHeight / dbBitmapHeight;
    }

    for (var i = 0; i < visionTextRectanglesSimplified.length; i++) {
        var visionWordModel = visionTextRectanglesSimplified[i];

        if (visionWordModel.text === "<br>") {
            currentDiv = document.createElement('div');
            containerDiv.appendChild(currentDiv);
        } else {
            var x = Math.round(visionWordModel.left * scaleX * updatedScale);
            var y = Math.round(visionWordModel.top * scaleY * updatedScale);

            var span = document.createElement('span');
            span.className = 'text-element';
            span.style.cssText = "font-size: " +
                visionWordModel.height * scaleY * 1.2 * updatedScale + "px; left: " +
                x + "px; top: " + y + "px; " +
                "width:" + visionWordModel.width + "px; " +
                "height:" + visionWordModel.height + "px;";
            span.textContent = visionWordModel.text + "\u00A0";

            currentDiv.appendChild(span);
        }
    }
}

function selectAllText() {
    var range = document.createRange();
    range.selectNode(document.body);
    window.getSelection().removeAllRanges();
    window.getSelection().addRange(range);
    var selectedText = document.getSelection().toString();
    return selectedText;
}

document.addEventListener('copy', function(e) {
    var selectedText = window.getSelection().toString();
    e.clipboardData.setData('text/plain', selectedText);
    e.preventDefault();

    Android.showToast("Text copied to clipboard");
});