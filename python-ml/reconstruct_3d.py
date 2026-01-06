import sys
import os
import time

image_folder = sys.argv[1]

output_dir = "D:/DESKTOP FILES/Projects/3dImageReconstruction/outputs"
os.makedirs(output_dir, exist_ok=True)

model_path = os.path.join(output_dir, "model.obj")

print("Processing images from:", image_folder)
time.sleep(5)  # simulate ML processing time

with open(model_path, "w") as f:
    f.write("""
# Simple cube model
v 0 0 0
v 1 0 0
v 1 1 0
v 0 1 0
v 0 0 1
v 1 0 1
v 1 1 1
v 0 1 1
f 1 2 3 4
f 5 6 7 8
f 1 2 6 5
f 2 3 7 6
f 3 4 8 7
f 4 1 5 8
""")

print("3D model generated at:", model_path)
