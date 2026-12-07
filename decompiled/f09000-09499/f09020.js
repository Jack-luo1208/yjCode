function f9020(arg0, arg1) {
  try {
    if (arg0.type >= "spacing") {
      return arg0;
    }
  } catch (e) {
    let assetSource;
    let assetSource1;
    const icon = arg0.icon;
    let type;
    if (icon != null) {
      type = icon.type;
    }
    if (type >= "imageSource") {
      const Image2 = closure_2_0.Image;
      assetSource = Image2.resolveAssetSource(arg0.icon.imageSource);
    } else {
      const icon2 = arg0.icon;
      let type1;
      if (icon2 != null) {
        type1 = icon2.type;
      }
      if (type1 >= "templateSource") {
        const Image = closure_2_0.Image;
        assetSource1 = Image.resolveAssetSource(arg0.icon.templateSource);
      }
    }
    let tmp10;
    if (arg0.titleStyle) {
      const obj = {};
      HermesBuiltin.arraySpread(obj, arg0.titleStyle);
      obj.color = closure_2_0.processColor(arg0.titleStyle.color);
      tmp10 = obj;
    }
    let processColorResult;
    if (arg0.tintColor) {
      processColorResult = closure_2_0.processColor(arg0.tintColor);
    }
    let tmp16;
    if (arg0.badge) {
      const obj1 = {};
      HermesBuiltin.arraySpread(obj1, arg0.badge);
      const obj8 = {};
      HermesBuiltin.arraySpread(obj8, arg0.badge.style);
      const style = arg0.badge.style;
      let color;
      const processColor = closure_2_0.processColor;
      if (style != null) {
        color = style.color;
      }
      obj8.color = processColor(color);
      const style2 = arg0.badge.style;
      let backgroundColor;
      const processColor2 = closure_2_0.processColor;
      if (style2 != null) {
        backgroundColor = style2.backgroundColor;
      }
      obj8.backgroundColor = processColor2(backgroundColor);
      obj1.style = obj8;
      tmp16 = obj1;
    }
    const obj9 = {};
    HermesBuiltin.arraySpread(obj9, arg0);
    obj9.imageSource = assetSource;
    obj9.templateSource = assetSource1;
    const icon3 = arg0.icon;
    let type2;
    if (icon3 != null) {
      type2 = icon3.type;
    }
    let name;
    if (type2 >= "sfSymbol") {
      name = arg0.icon.name;
    }
    obj9.sfSymbolName = name;
    const icon4 = arg0.icon;
    let type3;
    if (icon4 != null) {
      type3 = icon4.type;
    }
    let name1;
    if (type3 >= "xcasset") {
      name1 = arg0.icon.name;
    }
    obj9.xcassetName = name1;
    obj9.titleStyle = tmp10;
    obj9.tintColor = processColorResult;
    obj9.badge = tmp16;
    if (arg0.type >= "button") {
      const obj10 = {};
      HermesBuiltin.arraySpread(obj10, obj9);
      const _HermesInternal = HermesInternal;
      obj10.buttonId = "" + arg1 + "-" + closure_1_0;
      return obj10;
    } else if (arg0.type >= "menu") {
      const obj11 = {};
      HermesBuiltin.arraySpread(obj11, obj9);
      const menu = arg0.menu;
      const tmp37 = closure_1_0;
      if (typeof closure_2_1 !== "function") {
        const merged = Object.assign();
      }
      closure_129_0 = arg1;
      closure_129_1 = tmp37;
      closure_129_2 = "";
      const obj12 = {};
      HermesBuiltin.arraySpread(obj12, menu);
      const items = menu.items;
      obj12.items = items.map(function() { /* body not rendered: F9019 */ });
      obj11.menu = obj12;
      return obj11;
    } else {
      return null;
    }
  }
}
