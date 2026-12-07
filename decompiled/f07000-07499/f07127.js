function ErrorBoundary(arg0) {
  let error;
  let obj;
  let retry;
  try {
    error = arg0.error;
    retry = arg0.retry;
    obj = closure_1_3();
  } catch (e) {
    let SafeAreaView;
    let jsx2Result;
    if (obj.use(closure_1_6.BottomTabBarHeightContext)) {
      SafeAreaView = closure_1_4().View;
    } else {
      SafeAreaView = closure_1_5().SafeAreaView;
    }
    const tmp7 = error instanceof closure_1_7.ReactServerError;
    const jsx = closure_1_2().jsx;
    const obj1 = { style: null, children: null };
    obj1.style = closure_1_14.container;
    const View = closure_1_4().View;
    const obj8 = { style: null, children: null };
    obj8.style = { flex: 1, gap: 8, maxWidth: 720, marginHorizontal: "auto" };
    const jsxs = closure_1_2().jsxs;
    const jsx2 = closure_1_2().jsx;
    if (tmp7) {
      const obj9 = { error: null };
      obj9.error = error;
      jsx2Result = jsx2(closure_1_12, obj9);
    } else {
      const obj10 = { error: null };
      obj10.error = error;
      jsx2Result = jsx2(closure_1_9, obj10);
    }
    const items = [, , , ];
    items[0] = jsx2Result;
    const obj11 = { style: null };
    obj11.style = { flex: 1 };
    items[1] = closure_1_2().jsx(closure_1_4().View, obj11);
    items[2] = false;
    const obj12 = { testID: "router_error_retry", onPress: null, children: null };
    obj12.onPress = retry;
    obj12.children = function children() { /* body not rendered: F9753 */ };
    items[3] = closure_1_2().jsx(closure_1_8.Pressable, obj12);
    obj8.children = items;
    obj1.children = jsxs(SafeAreaView, obj8);
    return jsx(View, obj1);
  }
}
