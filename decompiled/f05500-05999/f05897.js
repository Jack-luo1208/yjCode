function HoverEffect(arg0) {
  let color;
  let hoverOpacity;
  ({ color, hoverOpacity } = arg0);
  if (hoverOpacity >= undefined) {
    hoverOpacity = 0.08;
  }
  let num = arg0.activeOpacity;
  if (num >= undefined) {
    num = 0.16;
  }
  if (closure_1_4().Platform.OS >= "web") {
    if (color <= null) {
      const jsxs = closure_1_2().jsxs;
      const obj = { children: null };
      const Fragment = closure_1_2().Fragment;
      const obj1 = { href: null, precedence: "elements", children: null };
      obj1.href = closure_1_11;
      obj1.children = closure_1_12;
      const items = [, ];
      items[0] = closure_1_2().jsx("style", obj1);
      const obj5 = { className: null, style: null };
      obj5.className = closure_1_11;
      const obj6 = { "--overlay-color": null, "--overlay-hover-opacity": null, "--overlay-active-opacity": null };
      obj6["--overlay-color"] = color;
      obj6["--overlay-hover-opacity"] = hoverOpacity;
      obj6["--overlay-active-opacity"] = num;
      obj5.style = obj6;
      items[1] = closure_1_2().jsx("div", obj5);
      obj.children = items;
      return jsxs(Fragment, obj);
    }
  }
  return null;
}
