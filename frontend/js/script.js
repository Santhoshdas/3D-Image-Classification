function uploadImage() {

    const input = document.getElementById("imageInput");

    if (!input.files || input.files.length === 0) {
        alert("Please select images");
        return;
    }

    const formData = new FormData();

    // IMPORTANT: SAME NAME "files"
    for (let i = 0; i < input.files.length; i++) {
        formData.append("files", input.files[i]);
    }

    fetch("http://localhost:8080/upload", {
        method: "POST",
        body: formData
    })
    .then(res => res.text())
    .then(data => {
        document.getElementById("status").innerText = data;
        show3DModel();   // ✅ CALL HERE ONLY
    })
    .catch(err => {
        console.error(err);
        document.getElementById("status").innerText = "Upload failed";
    });
}

function show3DModel() {

    const container = document.getElementById("viewer");
    container.innerHTML = "";

    const scene = new THREE.Scene();
    scene.background = new THREE.Color(0xf0f0f0);

    const camera = new THREE.PerspectiveCamera(
        75,
        container.clientWidth / container.clientHeight,
        0.1,
        1000
    );
    camera.position.z = 5;

    const renderer = new THREE.WebGLRenderer({ antialias: true });
    renderer.setSize(container.clientWidth, container.clientHeight);
    container.appendChild(renderer.domElement);

    scene.add(new THREE.AmbientLight(0x404040));

    const light = new THREE.DirectionalLight(0xffffff, 1);
    light.position.set(1, 1, 1);
    scene.add(light);

    const loader = new THREE.OBJLoader();

    loader.load("http://localhost:8080/result", function (object) {

        object.scale.set(1, 1, 1);
        scene.add(object);

        function animate() {
            requestAnimationFrame(animate);
            object.rotation.y += 0.01; // ✅ CORRECT ROTATION
            renderer.render(scene, camera);
        }

        animate();
    });
}
