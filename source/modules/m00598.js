module.exports = function f600(global, require, importDefault, importAll, module, exports, dependencyMap) {
  try {
    class RootLayout {
      constructor() {
        obj = { children: null };
        obj1 = { children: closure_1_5.jsx(closure_1_8, {}) };
        jsx = closure_1_5.jsx;
        SafeAreaProvider = closure_1_2.SafeAreaProvider;
        obj.children = closure_1_5.jsx(closure_1_3.AppProvider, obj1);
        return jsx(SafeAreaProvider, obj);
      }
    }
  } catch (e) {
    closure_6 = RootLayout;
    closure_8 = function Shell() {

  let ready;
  let theme;
  let useApp;
  try {
    useApp = closure_3.useApp;
  } catch (e) {
    const app = useApp();
    ({ theme, ready } = app);
    const str = closure_1.usePathname();
    let str3 = str.replace(/\/+$/, "");
    const tmp3 = closure_1;
    if (!str3) {
      str3 = "/";
    }
    const obj = closure_5;
    if (ready) {
      const obj1 = { style: null, children: null };
      const obj12 = { flex: 1, backgroundColor: null };
      obj12.backgroundColor = theme.colors.bg;
      obj1.style = obj12;
      let str4 = "dark-content";
      const jsxs = obj.jsxs;
      const View2 = closure_0.View;
      const jsx2 = obj.jsx;
      const StatusBar = closure_0.StatusBar;
      const tmp7 = closure_0;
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
        jsxResult = obj.jsx(closure_4.BottomTabs, {});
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
      const View = closure_0.View;
      obj18.children = obj.jsx(closure_0.ActivityIndicator, obj20);
      return jsx(View, obj18);
    }
  }

};
    class RootLayout {
      constructor() {
        obj = { children: null };
        obj1 = { children: closure_1_5.jsx(closure_1_8, {}) };
        jsx = closure_1_5.jsx;
        SafeAreaProvider = closure_1_2.SafeAreaProvider;
        obj.children = closure_1_5.jsx(closure_1_3.AppProvider, obj1);
        return jsx(SafeAreaProvider, obj);
      }
    }
    const _Object = Object;
    const obj = { enumerable: true, get: null };
    obj.get = function get() {

  return closure_6;

};
    Object.defineProperty(exports, "default", obj);
    const _module = require(50);
    closure_0 = require(300);
    closure_1 = require(599);
    closure_2 = require(603);
    closure_3 = require(1119);
    closure_4 = require(1144);
    closure_5 = require(227);
    closure_7 = ["/", "/chat", "/knowledge", "/me"];
  }
}
