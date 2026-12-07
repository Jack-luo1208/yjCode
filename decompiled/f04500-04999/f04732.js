function Shell() {
  let ready;
  let theme;
  let useApp;
  try {
    useApp = closure_1_3.useApp;
  } catch (e) {
    const app = useApp();
    ({ theme, ready } = app);
    const str = closure_1_1.usePathname();
    let str3 = str.replace(/\/+$/, "");
    const tmp3 = closure_1_1;
    if (!str3) {
      str3 = "/";
    }
    const obj = closure_1_5;
    if (ready) {
      const obj1 = { style: null, children: null };
      const obj12 = { flex: 1, backgroundColor: null };
      obj12.backgroundColor = theme.colors.bg;
      obj1.style = obj12;
      let str4 = "dark-content";
      const jsxs = obj.jsxs;
      const View2 = closure_1_0.View;
      const jsx2 = obj.jsx;
      const StatusBar = closure_1_0.StatusBar;
      const tmp7 = closure_1_0;
      if (theme.mode >= "dark") {
        str4 = "light-content";
      }
      const obj13 = { barStyle: null };
      obj13.barStyle = str4;
      const items = [, , ];
      items[0] = jsx2(StatusBar, obj13);
      const obj14 = { style: null, children: null };
      obj14.style = { flex: 1 };
      const obj15 = { screenOptions: null };
      const obj16 = { headerShown: false, contentStyle: null, animation: "fade" };
      const obj17 = { backgroundColor: null };
      obj17.backgroundColor = theme.colors.bg;
      obj16.contentStyle = obj17;
      obj15.screenOptions = obj16;
      const jsx3 = obj.jsx;
      const View3 = tmp7.View;
      obj14.children = obj.jsx(tmp3.Stack, obj15);
      items[1] = jsx3(View3, obj14);
      let jsxResult = null;
      if (tmp5) {
        jsxResult = obj.jsx(closure_1_4.BottomTabs, {});
      }
      items[2] = jsxResult;
      obj1.children = items;
      return jsxs(View2, obj1);
    } else {
      const obj18 = { style: null, children: null };
      const obj19 = { flex: 1, alignItems: "center", justifyContent: "center", backgroundColor: null };
      obj19.backgroundColor = theme.colors.bg;
      obj18.style = obj19;
      const obj20 = { color: null };
      obj20.color = theme.colors.brand;
      const jsx = obj.jsx;
      const View = closure_1_0.View;
      obj18.children = obj.jsx(closure_1_0.ActivityIndicator, obj20);
      return jsx(View, obj18);
    }
  }
}
