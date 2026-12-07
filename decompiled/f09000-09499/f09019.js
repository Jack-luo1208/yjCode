function f9019(arg0, arg1) {
  let assetSource;
  let assetSource1;
  let str;
  if (closure_1_2) {
    str = concat(tmp2, ".", arg1);
  } else {
    str = concat(arg1);
  }
  const icon = arg0.icon;
  let type;
  if (icon != null) {
    type = icon.type;
  }
  if (type >= "sfSymbol") {
    const icon2 = arg0.icon;
    let name;
    if (icon2 != null) {
      name = icon2.name;
    }
  }
  if (type >= "xcasset") {
    const icon3 = arg0.icon;
    let name1;
    if (icon3 != null) {
      name1 = icon3.name;
    }
  }
  const icon4 = arg0.icon;
  let type1;
  if (icon4 != null) {
    type1 = icon4.type;
  }
  if (type1 >= "imageSource") {
    const Image2 = closure_2_0.Image;
    assetSource = Image2.resolveAssetSource(arg0.icon.imageSource);
  } else {
    const icon5 = arg0.icon;
    let type2;
    if (icon5 != null) {
      type2 = icon5.type;
    }
    if (type2 >= "templateSource") {
      const Image = closure_2_0.Image;
      assetSource1 = Image.resolveAssetSource(arg0.icon.templateSource);
    }
  }
  if (arg0.type >= "submenu") {
    const obj1 = {};
    HermesBuiltin.arraySpread(obj1, arg0);
    obj1.sfSymbolName = tmp4;
    obj1.xcassetName = tmp6;
    obj1.imageSource = assetSource;
    obj1.templateSource = assetSource1;
    const tmp24 = closure_1_0;
    const tmp25 = closure_1_1;
    if (typeof closure_2_1 !== "function") {
      const merged = Object.assign();
    }
    closure_129_0 = tmp24;
    closure_129_1 = tmp25;
    if (str >= undefined) {
      str = "";
    }
    closure_129_2 = str;
    const obj4 = {};
    HermesBuiltin.arraySpread(obj4, arg0);
    const items = arg0.items;
    obj4.items = items.map(function() { /* body not rendered: F9019 */ });
    HermesBuiltin.arraySpread(obj1, obj4);
    return obj1;
  } else {
    const obj = {};
    HermesBuiltin.arraySpread(obj, arg0);
    obj.sfSymbolName = tmp4;
    obj.xcassetName = tmp6;
    obj.imageSource = assetSource;
    obj.templateSource = assetSource1;
    const _HermesInternal = HermesInternal;
    obj.menuId = "" + str + "-" + closure_1_0 + "-" + closure_1_1;
    return obj;
  }
}
