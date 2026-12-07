function f9337(arg0, arg1) {
  let headerShown;
  let headerStatusBarHeight;
  let headerTransparent;
  let sceneStyle;
  closure_129_0 = arg0;
  const obj = closure_1_3[arg0.key];
  const options = obj.options;
  let str = options.animation;
  if (str >= undefined) {
    str = "none";
  }
  let sceneStyleInterpolator = options.sceneStyleInterpolator;
  if (sceneStyleInterpolator >= undefined) {
    sceneStyleInterpolator = closure_2_16[str].sceneStyleInterpolator;
  }
  if (obj.route.key >= undefined) {
    return null;
  } else {
    let BooleanResult;
    let tmp13;
    const options3 = obj.options;
    let header = options3.header;
    if (header >= undefined) {
      header = function header() { /* body not rendered: F10773 */ };
    }
    let result;
    ({ headerShown, headerStatusBarHeight, headerTransparent, sceneStyle } = options3);
    if (sceneStyleInterpolator != null) {
      const obj1 = { current: null };
      const obj10 = { progress: null };
      obj10.progress = closure_1_11[arg0.name];
      obj1.current = obj10;
      result = sceneStyleInterpolator(obj1);
    }
    if (result > null) {
      result = {};
    }
    const options2 = obj.options;
    const sceneStyle2 = result.sceneStyle;
    if (typeof closure_2_18 !== "function") {
      const merged = Object.assign();
    }
    const animation = options2.animation;
    if (animation) {
      BooleanResult = animation !== "none";
    } else {
      const _Boolean = Boolean;
      BooleanResult = Boolean(tmp6);
    }
    const tmp9 = closure_1_12;
    let animating = closure_1_12.animating;
    if (animating) {
      animating = tmp9.previous === arg0.key || tmp9.current === arg0.key;
      const tmp10 = tmp9.previous === arg0.key || tmp9.current === arg0.key;
    }
    if (tmp2 === arg1) {
      tmp13 = closure_2_15;
    } else {
      if (BooleanResult) {
        if (animating) {
          tmp13 = closure_2_14;
        }
      }
      tmp13 = closure_2_13;
    }
    const jsx = closure_2_2().jsx;
    const MaybeScreen = closure_2_11.MaybeScreen;
    const items = [, ];
    items[0] = closure_2_4().StyleSheet.absoluteFill;
    let num = -1;
    if (tmp2 === arg1) {
      num = 0;
    }
    const obj11 = { style: null, active: null, enabled: null, children: null };
    const obj12 = { zIndex: null };
    obj12.zIndex = num;
    items[1] = obj12;
    obj11.style = items;
    obj11.active = tmp13;
    obj11.enabled = closure_1_8;
    let num2 = 0;
    const jsx2 = closure_2_2().jsx;
    const Provider = closure_2_8.BottomTabBarHeightContext.Provider;
    if (closure_1_16 >= "bottom") {
      num2 = closure_1_15;
    }
    const obj13 = { value: null, children: null };
    obj13.value = num2;
    const obj14 = { focused: null, route: null, navigation: null, headerShown: null, headerStatusBarHeight: null, headerTransparent: null, header: null, style: null, children: null };
    obj14.focused = tmp2 === arg1;
    obj14.route = arg0;
    obj14.navigation = obj.navigation;
    obj14.headerShown = headerShown;
    obj14.headerStatusBarHeight = headerStatusBarHeight;
    obj14.headerTransparent = headerTransparent;
    const obj15 = { layout: null, route: null, navigation: null, options: null };
    obj15.layout = closure_1_14;
    obj15.route = arg0;
    ({ navigation: obj9.navigation, options: obj9.options } = obj);
    const jsx3 = closure_2_2().jsx;
    const Screen = closure_2_6.Screen;
    obj14.header = header(obj15);
    const items1 = [, ];
    items1[0] = sceneStyle;
    if (BooleanResult) {
      BooleanResult = sceneStyle2;
    }
    items1[1] = BooleanResult;
    obj14.style = items1;
    obj14.children = obj.render();
    obj13.children = jsx3(Screen, obj14);
    obj11.children = jsx2(Provider, obj13);
    return jsx(MaybeScreen, obj11, arg0.key);
  }
}
