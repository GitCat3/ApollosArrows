from PIL import Image
import os

pointfiles = [f.name for f in os.scandir("texture_bases/points")]
shaftfiles = [f.name for f in os.scandir("texture_bases/shafts")]
fletchingfiles = [f.name for f in os.scandir("texture_bases/fletchings")]

os.makedirs("output", exist_ok=True)

for pointfile in pointfiles:
    for shaftfile in shaftfiles:
        for fletchingfile in fletchingfiles:
            fletching = Image.open(f"texture_bases/fletchings/{fletchingfile}")
            shaft = Image.open(f"texture_bases/shafts/{shaftfile}")
            point = Image.open(f"texture_bases/points/{pointfile}")

            fletching.paste(shaft, (0, 0), shaft)
            fletching.paste(point, (0, 0), point)

            fletching_name = fletchingfile.split(".")[0]
            shaft_name = shaftfile.split(".")[0]
            point_name = pointfile.split(".")[0]
            fletching.save(f"output/{fletching_name}_{shaft_name}_{point_name}.png")