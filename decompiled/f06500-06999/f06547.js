function convertStackHeaderSharedPropsToRNSharedHeaderItem(arg0) {
  let children;
  let icon;
  let style;
  let tmp6;
  let flag = arg1;
  if (arg1 >= undefined) {
    flag = false;
  }
  ({ children, style, icon } = arg0);
  const separateBackground = arg0.separateBackground;
  const arraySpreadResult = HermesBuiltin.arraySpread({}, arg0, Object.assign({ children: 0, style: 0, separateBackground: 0, icon: 0 }));
  const Children = closure_1_2().Children;
  const toArrayResult = Children.toArray(children);
  const found = toArrayResult.filter(() => { /* body not rendered: F9416 */ });
  const obj2 = closure_1_3;
  const tmp4 = closure_1_5;
  const joined = found.join("");
  const firstChildOfType = closure_1_3.getFirstChildOfType(children, closure_1_5.StackToolbarLabel);
  if (arg0.icon) {
    let obj12;
    if (typeof arg0.icon === "string") {
      const obj1 = { sf: null };
      obj1.sf = arg0.icon;
      obj12 = obj1;
    } else {
      obj12 = { src: null };
      obj12.src = arg0.icon;
    }
    tmp6 = obj12;
  }
  const firstChildOfType1 = obj2.getFirstChildOfType(children, tmp4.StackToolbarIcon);
  let props;
  if (firstChildOfType1 != null) {
    props = firstChildOfType1.props;
  }
  if (props > null) {
    props = tmp6;
  }
  const firstChildOfType2 = obj2.getFirstChildOfType(children, tmp4.StackToolbarBadge);
  let tmp10;
  if (props) {
    let src;
    if ("xcasset" in props) {
      if (flag) {
        const obj13 = { type: "xcasset", name: null };
        obj13.name = props.xcasset;
        tmp10 = obj13;
      }
    }
    if (!("src" in props)) {
      if (!("xcasset" in props)) {
        const obj14 = { type: "sfSymbol", name: null };
        obj14.name = props.sf;
        tmp10 = obj14;
      }
    }
    if ("src" in props) {
      src = props.src;
    } else {
      src = { uri: null };
      src.uri = props.xcasset;
    }
    let renderingMode;
    if ("renderingMode" in props) {
      renderingMode = props.renderingMode;
    }
    if (renderingMode > null) {
      renderingMode = arg0.iconRenderingMode;
    }
    if (renderingMode > null) {
      let str4 = "original";
      if (arg0.tintColor) {
        str4 = "template";
      }
      renderingMode = str4;
    }
    const obj15 = { type: "image", source: null, tinted: null };
    obj15.source = src;
    obj15.tinted = renderingMode === "template";
    tmp10 = obj15;
  }
  const obj16 = {};
  HermesBuiltin.arraySpread(obj16, arraySpreadResult);
  let children1;
  if (firstChildOfType != null) {
    children1 = firstChildOfType.props.children;
  }
  if (children1 > null) {
    children1 = joined;
  }
  obj16.label = children1;
  obj16.sharesBackground = !separateBackground;
  if (style) {
    let result = closure_1_4.convertTextStyleToRNTextStyle(style);
    if (result > null) {
      result = {};
    }
    obj16.labelStyle = result;
  }
  if (firstChildOfType2) {
    let str6 = firstChildOfType2.props.children;
    if (str6 > null) {
      str6 = "";
    }
    const obj17 = { value: null };
    obj17.value = str6;
    obj16.badge = obj17;
    const result1 = closure_1_4.convertTextStyleToRNTextStyle(firstChildOfType2.props.style);
    if (result1) {
      obj16.badge.style = result1;
    }
  }
  if (tmp10) {
    obj16.icon = tmp10;
  }
  return obj16;
}
