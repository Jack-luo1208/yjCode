function ScreenView(arg0) {
  let descriptor;
  let isPreloaded;
  let options;
  let preventNativeDismiss;
  let routeKey;
  let routeName;
  try {
  } catch (e) {
    ({ descriptor, options } = arg0);
    ({ routeKey, routeName, isPreloaded, preventNativeDismiss } = arg0);
    const obj = {};
    const arraySpreadResult = HermesBuiltin.arraySpread(obj, arg0, Object.assign({ routeKey: 0, routeName: 0, descriptor: 0, options: 0, isPreloaded: 0, preventNativeDismiss: 0 }));
    const obj2 = closure_1_3();
    obj2.useRef(false);
    const items = [, ];
    items[0] = options;
    items[1] = routeName;
    const obj3 = closure_1_3();
    const effect = obj3.useEffect(() => { /* body not rendered: F9782 */ }, items);
    const obj1 = { title: null, hidden: null, transparent: null, backButtonHidden: null };
    obj1.title = options.title;
    let tmp10;
    if (options.headerShown < undefined) {
      tmp10 = !options.headerShown;
    }
    obj1.hidden = tmp10;
    obj1.transparent = options.headerTransparent;
    let tmp11;
    if (options.headerBackVisible < undefined) {
      tmp11 = !options.headerBackVisible;
    }
    obj1.backButtonHidden = tmp11;
    let str = "attached";
    const jsxs = closure_1_2().jsxs;
    const Screen = closure_1_5.StackV5.Screen;
    const tmp13 = closure_1_5;
    if (isPreloaded) {
      str = "detached";
    }
    const obj8 = { activityMode: null, screenKey: null, preventNativeDismiss: null };
    obj8.activityMode = str;
    obj8.screenKey = routeKey;
    obj8.preventNativeDismiss = preventNativeDismiss;
    HermesBuiltin.arraySpread(obj8, arraySpreadResult);
    const jsx = closure_1_2().jsx;
    const obj9 = { style: null, children: null };
    obj9.style = closure_1_11.scene;
    const View = closure_1_4().View;
    obj9.children = descriptor.render();
    const items1 = [, ];
    items1[0] = jsx(View, obj9);
    const obj10 = {};
    const jsx2 = closure_1_2().jsx;
    const HeaderConfig = tmp13.StackV5.HeaderConfig;
    HermesBuiltin.arraySpread(obj10, obj1);
    items1[1] = jsx2(HeaderConfig, obj10);
    obj8.children = items1;
    return jsxs(Screen, obj8);
  }
}
