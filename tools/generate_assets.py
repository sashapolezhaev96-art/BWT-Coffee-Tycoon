#!/usr/bin/env python3
"""Generate original pixel textures and low-poly item geometry for BWT Coffee Tycoon."""
import json, os, struct, zlib
ROOT="src/main/resources/assets/bwtcoffee"
def png(path, pixels, w=16, h=16):
    raw=b"".join(b"\0"+bytes(sum((list(px) for px in pixels[y*w:(y+1)*w]), [])) for y in range(h))
    def chunk(t,d): return struct.pack(">I",len(d))+t+d+struct.pack(">I",zlib.crc32(t+d)&0xffffffff)
    data=b"\x89PNG\r\n\x1a\n"+chunk(b"IHDR",struct.pack(">2I5B",w,h,8,6,0,0,0))+chunk(b"IDAT",zlib.compress(raw))+chunk(b"IEND",b"")
    os.makedirs(os.path.dirname(path),exist_ok=True); open(path,"wb").write(data)
def texture(name, base, accent, dark):
    p=[]
    for y in range(16):
        for x in range(16):
            if (x+y)%7==0: c=accent
            elif y>11: c=dark
            else: c=base
            if name=="bwt_cup" and (5<=x<=10 and 3<=y<=12): c=(245,239,222,255) if y<11 else (30,25,22,255)
            if name=="espresso" and y<5: c=(196,119,57,255)
            if name=="espresso_machine":
                if y in (2,3,12,13) or x in (2,3,12,13): c=(30,28,27,255)
                if 5<=x<=10 and 5<=y<=9: c=(194,143,72,255)
                if y==11 and 6<=x<=9: c=(220,190,135,255)
            p.append(c)
    png(f"{ROOT}/textures/item/{name}.png",p)
    if name in ("espresso_machine","coffee_grinder"): png(f"{ROOT}/textures/block/{name}.png",p)
texture("coffee_beans",(91,53,29,255),(145,92,49,255),(52,30,19,255))
texture("roasted_beans",(49,27,19,255),(105,59,32,255),(25,16,13,255))
texture("bwt_cup",(30,30,32,255),(212,171,91,255),(12,12,13,255))
texture("espresso",(91,48,25,255),(226,174,105,255),(44,24,16,255))
texture("latte",(204,174,130,255),(245,228,194,255),(115,77,49,255))
texture("mocha",(91,49,34,255),(177,111,72,255),(45,27,22,255))
texture("espresso_machine",(49,45,42,255),(212,171,91,255),(20,19,18,255))
texture("ground_coffee",(88,55,34,255),(142,96,59,255),(49,31,22,255))
texture("coffee_grinder",(57,54,51,255),(212,171,91,255),(24,23,22,255))
def model(name, tex, elements, display=None):
    obj={"parent":"minecraft:item/generated","textures":{"layer0":f"bwtcoffee:item/{tex}"},"elements":elements}
    if display: obj["display"]=display
    path=f"{ROOT}/models/item/{name}.json"; os.makedirs(os.path.dirname(path),exist_ok=True)
    open(path,"w").write(json.dumps(obj,indent=2)+"\n")
def cube(a,b,uv): return {"from":a,"to":b,"faces":{f:{"texture":"#layer0","uv":uv} for f in ["north","south","east","west","up","down"]}}
model("coffee_beans","coffee_beans",[cube([5,2,5],[11,8,11],[0,0,16,16])])
model("roasted_beans","roasted_beans",[cube([5,2,5],[11,8,11],[0,0,16,16]),cube([6,7,6],[10,10,10],[0,0,16,16])])
model("paper_cup","bwt_cup",[cube([4,1,4],[12,13,12],[0,0,16,16]),cube([3,12,3],[13,14,13],[0,0,16,16])])
model("bwt_espresso","espresso",[cube([4,1,4],[12,8,12],[0,0,16,16]),cube([3,8,3],[13,10,13],[0,0,16,16])])
model("bwt_latte","latte",[cube([4,1,4],[12,8,12],[0,0,16,16]),cube([3,8,3],[13,10,13],[0,0,16,16])])
model("bwt_mocha","mocha",[cube([4,1,4],[12,8,12],[0,0,16,16]),cube([3,8,3],[13,10,13],[0,0,16,16])])
model("ground_coffee","ground_coffee",[cube([4,2,4],[12,7,12],[0,0,16,16])])
model("coffee_grinder","coffee_grinder",[cube([3,1,3],[13,10,13],[0,0,16,16]),cube([5,10,5],[11,15,11],[0,0,16,16])])
