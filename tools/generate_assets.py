#!/usr/bin/env python3
"""Generate higher-resolution BWT Coffee Tycoon textures and detailed block models."""
import json, os, struct, zlib, math

ROOT = "src/main/resources/assets/bwtcoffee"
SIZE = 64
TRANSPARENT = (0, 0, 0, 0)

def canvas(size=SIZE, color=TRANSPARENT):
    return [color for _ in range(size * size)]

def put(p, x, y, color, size=SIZE):
    if 0 <= x < size and 0 <= y < size:
        p[y * size + x] = color

def rect(p, x1, y1, x2, y2, color, size=SIZE):
    for y in range(max(0, y1), min(size, y2)):
        for x in range(max(0, x1), min(size, x2)):
            put(p, x, y, color, size)

def line(p, x1, y1, x2, y2, color, width=1, size=SIZE):
    dx, dy = abs(x2-x1), abs(y2-y1)
    sx, sy = (1 if x1<x2 else -1), (1 if y1<y2 else -1)
    err = dx-dy
    while True:
        rect(p, x1-width//2, y1-width//2, x1+(width+1)//2, y1+(width+1)//2, color, size)
        if x1 == x2 and y1 == y2: break
        e2 = 2*err
        if e2 > -dy: err -= dy; x1 += sx
        if e2 < dx: err += dx; y1 += sy

def ellipse(p, cx, cy, rx, ry, color, size=SIZE):
    for y in range(max(0, cy-ry), min(size, cy+ry+1)):
        for x in range(max(0, cx-rx), min(size, cx+rx+1)):
            if ((x-cx)/max(rx,1))**2 + ((y-cy)/max(ry,1))**2 <= 1:
                put(p, x, y, color, size)

def polygon(p, pts, color, size=SIZE):
    ymin=max(0,min(y for _,y in pts)); ymax=min(size-1,max(y for _,y in pts))
    for y in range(ymin,ymax+1):
        xs=[]
        for i in range(len(pts)):
            x1,y1=pts[i]; x2,y2=pts[(i+1)%len(pts)]
            if y1==y2: continue
            if min(y1,y2)<=y<max(y1,y2):
                xs.append(int(x1+(y-y1)*(x2-x1)/(y2-y1)))
        if xs:
            for x in range(max(0,min(xs)),min(size,max(xs)+1)): put(p,x,y,color,size)

def write_png(path, pixels, w=SIZE, h=SIZE):
    raw=b"".join(b"\0"+bytes(sum((list(px) for px in pixels[y*w:(y+1)*w]),[])) for y in range(h))
    def chunk(kind,data):
        return struct.pack(">I",len(data))+kind+data+struct.pack(">I",zlib.crc32(kind+data)&0xffffffff)
    data=b"\x89PNG\r\n\x1a\n"
    data+=chunk(b"IHDR",struct.pack(">2I5B",w,h,8,6,0,0,0))
    data+=chunk(b"IDAT",zlib.compress(raw,9))+chunk(b"IEND",b"")
    os.makedirs(os.path.dirname(path),exist_ok=True)
    with open(path,"wb") as f: f.write(data)

def save_item(name,p):
    write_png(f"{ROOT}/textures/item/{name}.png",p)

# 64x64 hand-detailed product illustrations: clean silhouettes, shading, labels and highlights.
def beans_icon(roasted=False):
    p=canvas()
    beans=[(17,18),(34,14),(46,27),(24,34),(42,45),(12,48),(31,55),(53,53),(10,29)]
    for i,(x,y) in enumerate(beans):
        c=(57,31,20,255) if roasted else (112,69,37,255)
        hi=(151,91,48,255) if roasted else (190,133,72,255)
        ellipse(p,x+1,y+2,7,5,(20,13,10,255))
        ellipse(p,x,y,7,5,c)
        ellipse(p,x-2,y-2,3,2,hi)
        line(p,x-3,y-2,x+3,y+2,(27,17,13,255),2)
    return p

def cup_icon(drink):
    p=canvas()
    # soft cast shadow, tapered paper cup, rim and sleeve
    ellipse(p,32,55,20,4,(18,15,13,90))
    polygon(p,[(13,13),(51,13),(46,55),(19,55)],(30,27,25,255))
    polygon(p,[(16,16),(48,16),(43,52),(22,52)],(235,228,211,255))
    polygon(p,[(18,18),(27,18),(24,49),(21,49)],(255,249,235,255))
    rect(p,14,11,50,16,(248,244,232,255))
    rect(p,15,10,49,13,(185,148,91,255))
    if drink=="paper_cup":
        rect(p,20,30,44,43,(42,39,36,255))
        # gold BWT-style monogram mark
        for x in (24,30,36):
            rect(p,x,33,x+2,40,(218,177,99,255))
        rect(p,23,44,41,46,(180,137,68,255))
    else:
        # transparent glass with drink body and distinct crema / milk layers
        rect(p,20,18,44,50,(80,54,39,255) if drink=="espresso" else (196,143,89,255) if drink=="mocha" else (194,151,105,255))
        if drink=="espresso":
            rect(p,20,19,44,24,(225,174,94,255))
            rect(p,22,25,42,47,(71,36,22,255))
            rect(p,23,20,40,22,(245,207,137,255))
        elif drink=="latte":
            rect(p,21,19,43,27,(246,232,205,255))
            rect(p,21,28,43,47,(202,157,111,255))
            ellipse(p,32,23,7,3,(255,247,224,255))
            line(p,27,23,37,23,(183,130,82,255),2)
        else:
            rect(p,21,19,43,26,(241,218,180,255))
            rect(p,21,27,43,45,(106,57,38,255))
            rect(p,22,45,42,49,(190,121,76,255))
            ellipse(p,32,22,8,3,(255,240,211,255))
        # glass edge highlights
        line(p,20,18,22,49,(255,255,255,220),2)
        line(p,43,19,42,48,(255,244,222,170),1)
    return p

def grounds_icon():
    # Premium sealed BWT pouch of freshly ground coffee, not a flat pile of pixels.
    p=canvas()
    ellipse(p,32,55,22,4,(18,13,10,95))
    polygon(p,[(13,13),(51,13),(55,50),(49,57),(15,57),(9,50)],(37,27,20,255))
    polygon(p,[(16,16),(48,16),(51,48),(46,53),(18,53),(13,48)],(113,72,43,255))
    polygon(p,[(18,18),(26,18),(23,49),(18,47)],(164,112,68,255))
    rect(p,14,12,50,17,(38,30,24,255))
    line(p,16,19,48,19,(205,166,105,255),2)
    # Label panel and gold BWT seal.
    polygon(p,[(18,25),(46,25),(45,45),(19,45)],(28,27,25,255))
    rect(p,21,28,43,29,(211,174,105,255))
    for x in (23,29,35):
        rect(p,x,32,x+3,39,(224,188,119,255))
    rect(p,22,42,42,43,(196,151,82,255))
    # Small visible coffee grounds spilling from the opened top edge.
    for i in range(16):
        x=17+(i*11)%30; y=8+(i*7)%7
        put(p,x,y,(75+i%3*12,43+i%4*7,25,255))
    return p

def make_items():
    save_item("coffee_beans",beans_icon(False))
    save_item("roasted_beans",beans_icon(True))
    save_item("ground_coffee",grounds_icon())
    save_item("bwt_cup",cup_icon("paper_cup"))
    save_item("espresso",cup_icon("espresso"))
    save_item("latte",cup_icon("latte"))
    save_item("mocha",cup_icon("mocha"))

def material_texture(kind):
    p=canvas(color=(0,0,0,255))
    for y in range(SIZE):
        for x in range(SIZE):
            grain=((x*17+y*7+(x*y)%19)%13)-6
            if kind=="steel":
                v=max(0,min(255,144+grain+(4 if y%8==0 else 0)))
                c=(v,v+2 if v<253 else v,v+4 if v<251 else v,255)
            elif kind=="black":
                v=max(0,min(255,39+grain))
                c=(v,v,v+2,255)
            elif kind=="gold":
                v=max(0,min(255,174+grain*2))
                c=(v,min(255,v-22),max(0,v-75),255)
            elif kind=="screen":
                c=(8,31+(x+y)%8,29+(x*2+y)%12,255)
            elif kind=="glass":
                c=(91,120,112,150 if (x+y)%5 else 185)
            elif kind=="rubber":
                v=30+((x*3+y*5)%9)
                c=(v,v,v,255)
            else:
                c=(110,70,43,255)
            put(p,x,y,c)
    # fine horizontal brushed grain and subtle panel seams
    if kind=="steel":
        for y in range(2,SIZE,5): line(p,1,y,62,y,(184,188,189,255),1)
        for y in (0,63): line(p,0,y,63,y,(87,92,94,255),2)
    if kind=="black":
        for y in range(4,SIZE,12): line(p,3,y,60,y,(53,53,52,255),1)
    if kind=="gold":
        line(p,2,3,61,3,(238,205,133,255),2)
        line(p,2,60,61,60,(116,76,31,255),2)
    if kind=="screen":
        rect(p,5,7,59,57,(7,24,24,255))
        rect(p,8,10,56,53,(17,75,67,255))
        line(p,12,16,48,16,(99,204,174,255),2)
        line(p,12,22,35,22,(54,145,128,255),2)
        ellipse(p,46,39,5,5,(81,202,166,255))
    if kind=="glass":
        for x in (4,8,55,59): line(p,x,2,x,61,(201,221,210,210),2)
    return p

def save_block_texture(name,kind):
    write_png(f"{ROOT}/textures/block/{name}.png",material_texture(kind))

def save_json(path,obj):
    os.makedirs(os.path.dirname(path),exist_ok=True)
    with open(path,"w",encoding="utf-8") as f: json.dump(obj,f,indent=2); f.write("\n")

def face(texture):
    return {"texture":"#"+texture}

def cuboid(start,end,texture,overrides=None):
    faces={side:face(texture) for side in ("north","south","east","west","up","down")}
    if overrides: faces.update({side:face(tex) for side,tex in overrides.items()})
    return {"from":start,"to":end,"faces":faces}

def item_model(name,texture):
    # 1.21.11 item definition points to this generated, correctly textured sprite.
    save_json(f"{ROOT}/models/item/{name}.json",{"parent":"minecraft:item/generated","textures":{"layer0":f"bwtcoffee:item/{texture}"}})

def build_machine():
    # Compact commercial espresso machine: sealed plinth, body, raised brew head,
    # dual group handles, drip tray, control panel and cup-warming top.
    e=[
      cuboid([0,0,0],[16,2,16],"rubber"),
      cuboid([1,2,1],[15,13,15],"black"),
      cuboid([2,3,2],[14,12,14],"steel"),
      cuboid([2,3,0],[14,11,2],"black"),
      cuboid([3,8,0],[13,11,1],"screen"),
      cuboid([3,12,2],[13,14,14],"black"),
      cuboid([2,14,3],[14,15,13],"steel"),
      cuboid([4,15,4],[12,16,12],"rubber"),
      cuboid([4,2,0],[12,3,3],"gold"),
      cuboid([5,4,0],[11,6,2],"steel"),
      cuboid([5,6,0],[7,8,2],"gold"),
      cuboid([9,6,0],[11,8,2],"gold"),
      cuboid([5,2,3],[11,4,5],"steel"),
      cuboid([6,0,5],[10,1,13],"steel"),
      cuboid([6,1,5],[10,4,7],"black"),
      cuboid([7,4,5],[9,6,7],"gold"),
      cuboid([3,1,12],[13,2,14],"steel"),
      cuboid([1,2,5],[2,10,11],"rubber"),
      cuboid([14,2,5],[15,10,11],"rubber")
    ]
    save_json(f"{ROOT}/models/block/espresso_machine.json",{
      "ambientocclusion":True,
      "textures":{"steel":"bwtcoffee:block/machine_steel","black":"bwtcoffee:block/machine_black",
                  "gold":"bwtcoffee:block/machine_gold","screen":"bwtcoffee:block/machine_screen","rubber":"bwtcoffee:block/machine_rubber"},
      "elements":e
    })

def build_grinder():
    # Redesigned burr grinder with wide sealed plinth, angled-looking stepped housing,
    # transparent bean hopper, lid, front dial and grounds chute.
    e=[
      cuboid([0,0,0],[16,2,16],"rubber"),
      cuboid([1,2,2],[15,10,14],"black"),
      cuboid([2,3,3],[14,9,13],"steel"),
      cuboid([3,9,3],[13,11,13],"black"),
      cuboid([4,11,4],[12,14,12],"glass"),
      cuboid([5,14,5],[11,15,11],"glass"),
      cuboid([4,15,4],[12,16,12],"black"),
      cuboid([5,7,0],[11,9,2],"gold"),
      cuboid([6,5,0],[10,7,1],"screen"),
      cuboid([4,2,0],[12,3,3],"steel"),
      cuboid([5,3,0],[11,5,2],"black"),
      cuboid([3,1,3],[13,2,13],"steel"),
      cuboid([2,8,4],[14,9,12],"gold"),
      cuboid([6,2,13],[10,4,15],"black")
    ]
    save_json(f"{ROOT}/models/block/coffee_grinder.json",{
      "ambientocclusion":True,
      "textures":{"steel":"bwtcoffee:block/grinder_steel","black":"bwtcoffee:block/grinder_black",
                  "gold":"bwtcoffee:block/machine_gold","screen":"bwtcoffee:block/machine_screen",
                  "glass":"bwtcoffee:block/grinder_glass","rubber":"bwtcoffee:block/machine_rubber"},
      "elements":e
    })

def main():
    make_items()
    for name,kind in (("machine_steel","steel"),("machine_black","black"),("machine_gold","gold"),
                      ("machine_screen","screen"),("machine_rubber","rubber"),
                      ("grinder_steel","steel"),("grinder_black","black"),("grinder_glass","glass")):
        save_block_texture(name,kind)
    build_machine(); build_grinder()
    for name,tex in (("coffee_beans","coffee_beans"),("roasted_beans","roasted_beans"),
                     ("ground_coffee","ground_coffee"),("paper_cup","bwt_cup"),
                     ("bwt_espresso","espresso"),("bwt_latte","latte"),("bwt_mocha","mocha")):
        item_model(name,tex)
    for name in ("espresso_machine","coffee_grinder"):
        save_json(f"{ROOT}/models/item/{name}.json",{"parent":f"bwtcoffee:block/{name}"})
    for name in ("coffee_beans","roasted_beans","ground_coffee","paper_cup","bwt_espresso","bwt_latte","bwt_mocha","espresso_machine","coffee_grinder"):
        save_json(f"{ROOT}/items/{name}.json",{"model":{"type":"minecraft:model","model":f"bwtcoffee:item/{name}"}})
    print("Generated redesigned BWT coffee pouch art and upgraded espresso equipment models.")

if __name__=="__main__": main()
