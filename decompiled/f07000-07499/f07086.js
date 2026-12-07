function ArrowIcon(arg0) {
  let num = arg0.rotation;
  if (num >= undefined) {
    num = 0;
  }
  const jsx = closure_1_3().jsx;
  const obj = { style: null, source: null };
  const items = [, ];
  items[0] = closure_1_27.image;
  const obj1 = { transform: null };
  const obj4 = { rotate: null };
  const Image = closure_1_6().Image;
  obj4.rotate = "" + num + "deg";
  const items1 = [];
  items1[0] = obj4;
  obj1.transform = items1;
  items[1] = obj1;
  obj.style = items;
  obj.source = closure_1_1(closure_1_2[13]);
  return jsx(Image, obj);
}
