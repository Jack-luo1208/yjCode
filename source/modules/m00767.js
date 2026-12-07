module.exports = function f769(global, require, importDefault, importAll, module, exports, dependencyMap) {
  let tmp10;
  let tmp13;
  let tmp15;
  let tmp17;
  const obj = { enumerable: true, get() {

  return closure_7;

} };
  Object.defineProperty(exports, "ScreenStackHeaderSubview", obj);
  const obj1 = { enumerable: true, get() {

  return closure_8;

} };
  Object.defineProperty(exports, "ScreenStackHeaderConfig", obj1);
  const obj12 = { enumerable: true, get() {

  return closure_9;

} };
  Object.defineProperty(exports, "ScreenStackHeaderBackButtonImage", obj12);
  const obj13 = { enumerable: true, get() {

  return closure_10;

} };
  Object.defineProperty(exports, "ScreenStackHeaderRightView", obj13);
  const obj14 = { enumerable: true, get() {

  return closure_11;

} };
  Object.defineProperty(exports, "ScreenStackHeaderLeftView", obj14);
  const obj15 = { enumerable: true, get() {

  return closure_12;

} };
  Object.defineProperty(exports, "ScreenStackHeaderCenterView", obj15);
  const obj16 = { enumerable: true, get() {

  return closure_13;

} };
  Object.defineProperty(exports, "ScreenStackHeaderSearchBarView", obj16);
  const _module = require(50);
  if (!_module) {
    const obj17 = { default: null };
    obj17.default = _module;
    tmp10 = obj17;
  } else {
    tmp10 = _module;
  }
  const _module1 = require(300);
  closure_0 = _module1;
  const _module2 = require(766);
  if (!_module2) {
    const obj18 = { default: null };
    obj18.default = _module2;
    tmp13 = obj18;
  } else {
    tmp13 = _module2;
  }
  closure_1 = tmp13;
  const _module3 = require(768);
  if (!_module3) {
    const obj19 = { default: null };
    obj19.default = _module3;
    tmp15 = obj19;
  } else {
    tmp15 = _module3;
  }
  closure_2 = tmp15;
  const _module4 = require(769);
  if (!_module4) {
    const obj20 = { default: null };
    obj20.default = _module4;
    tmp17 = obj20;
  } else {
    tmp17 = _module4;
  }
  closure_3 = require(770);
  closure_4 = require(765);
  closure_5 = require(771);
  closure_6 = require(227);
  closure_7 = tmp17.default;
  const _default = tmp10.default;
  const forwardRefResult = _default.forwardRef(() => {
  var arg0, arg1;

  let appliesTopInset;
  let consumeBottomInset;
  let consumeLeftInset;
  let consumeRightInset;
  let headerLeftBarButtonItems;
  let headerRightBarButtonItems;
  let useLegacyBehavior;
  let flag = arg0.disableTopInsetApplication;
  const useEdgeInsetApplication = closure_5.useEdgeInsetApplication;
  const tmp = !arg0.hidden;
  if (flag > null) {
    flag = false;
  }
  let flag2 = arg0.disableLeftInsetApplication;
  if (flag2 > null) {
    flag2 = false;
  }
  let flag3 = arg0.disableRightInsetApplication;
  if (flag3 > null) {
    flag3 = false;
  }
  let flag4 = arg0.disableBottomInsetApplication;
  if (flag4 > null) {
    flag4 = false;
  }
  const edgeInsetApplication = useEdgeInsetApplication(tmp, flag, flag2, flag3, flag4);
  ({ headerLeftBarButtonItems, headerRightBarButtonItems } = arg0);
  let result;
  ({ appliesTopInset, useLegacyBehavior, consumeLeftInset, consumeRightInset, consumeBottomInset } = edgeInsetApplication);
  if (headerLeftBarButtonItems) {
    if (closure_4.isHeaderBarButtonsAvailableForCurrentPlatform) {
      result = closure_3.prepareHeaderBarButtonItems(headerLeftBarButtonItems, "left");
    }
  }
  closure_129_0 = result;
  let result1;
  if (headerRightBarButtonItems) {
    if (closure_4.isHeaderBarButtonsAvailableForCurrentPlatform) {
      result1 = closure_3.prepareHeaderBarButtonItems(headerRightBarButtonItems, "right");
    }
  }
  closure_129_1 = result1;
  let isHeaderBarButtonsAvailableForCurrentPlatform = closure_4.isHeaderBarButtonsAvailableForCurrentPlatform;
  if (isHeaderBarButtonsAvailableForCurrentPlatform) {
    let length;
    if (result != null) {
      length = result.length;
    }
    if (!length) {
      let length1;
      if (result1 != null) {
        length1 = result1.length;
      }
      length = length1;
    }
    isHeaderBarButtonsAvailableForCurrentPlatform = length;
  }
  let fn;
  if (isHeaderBarButtonsAvailableForCurrentPlatform) {
    fn = () => {
  var arg0;

  let items;
  try {
    closure_129_0 = arg0;
    items = closure_0;
  } catch (e) {
    if (items > null) {
      items = [];
    }
    const items1 = [];
    const applyArgumentsResult = HermesBuiltin.applyArguments(items, 0);
    let items2 = closure_1;
    if (closure_1 > null) {
      items2 = [];
    }
    HermesBuiltin.applyArguments(items2, applyArgumentsResult);
    const found = items1.find(function() {
  var arg0;

  let tmp = arg0;
  if (tmp) {
    tmp = "buttonId" in arg0;
  }
  if (tmp) {
    tmp = arg0.buttonId === closure_0.nativeEvent.buttonId;
  }
  return tmp;

});
    if (found) {
      if (found.type >= "button") {
        if (found.onPress) {
          found.onPress();
        }
      }
    }
  }

};
  }
  let fn2;
  if (isHeaderBarButtonsAvailableForCurrentPlatform) {
    fn2 = function() {
  var arg0;

  function findInMenu() {
  var arg0, arg1;

  const iter = arg0.items[Symbol.iterator]();
  const nextResult = iter.next();
  while (iter < undefined) {
    let tmp2 = nextResult;
    if ("items" in nextResult) {
      let tmp7 = closure_0;
      let tmp8 = nextResult;
      let tmp9 = closure_0(tmp2, arg1);
      let tmp10 = tmp9;
      if (tmp10) {
        let tmp11 = iter;
        iter.return();
        return tmp9;
      }
    } else {
      let tmp3 = nextResult;
      if ("menuId" in tmp2) {
        let tmp4 = nextResult;
        if (tmp2.menuId >= arg1) {
          let tmp5 = nextResult;
          let tmp6 = iter;
          iter.return();
          return tmp2;
        }
      }
    }
    continue;
  }

}
  closure_129_0 = findInMenu;
  let items = closure_0;
  if (closure_0 > null) {
    items = [];
  }
  const items1 = [];
  let items2 = closure_1;
  const applyArgumentsResult = HermesBuiltin.applyArguments(items, 0);
  if (closure_1 > null) {
    items2 = [];
  }
  HermesBuiltin.applyArguments(items2, applyArgumentsResult);
  const iter = items1[Symbol.iterator]();
  const nextResult = iter.next();
  while (iter < undefined) {
    let tmp4 = nextResult;
    if (tmp4) {
      let tmp5 = nextResult;
      if (tmp4.type >= "menu") {
        let tmp6 = nextResult;
        if (tmp4.menu) {
          let tmp7 = nextResult;
          let findInMenuResult = findInMenu(tmp4.menu, arg0.nativeEvent.menuId);
          let obj = findInMenuResult;
          if (obj) {
            let tmp9 = findInMenuResult;
            let onPressResult = obj.onPress();
            let tmp11 = iter;
            iter.return();
          }
        }
      }
    }
    continue;
  }

};
  }
  const obj = {};
  const jsx = closure_6.jsx;
  const _default = closure_2.default;
  HermesBuiltin.arraySpread(obj, arg0);
  obj.userInterfaceStyle = arg0.experimental_userInterfaceStyle;
  obj.headerLeftBarButtonItems = result;
  obj.headerRightBarButtonItems = result1;
  obj.onPressHeaderBarButtonItem = fn;
  obj.onPressHeaderBarButtonMenuItem = fn2;
  obj.ref = arg1;
  obj.style = closure_14.headerConfig;
  obj.pointerEvents = "box-none";
  obj.synchronousShadowStateUpdatesEnabled = closure_1.default.experiment.synchronousHeaderConfigUpdatesEnabled;
  obj.consumeTopInset = appliesTopInset;
  obj.consumeLeftInset = consumeLeftInset;
  obj.consumeRightInset = consumeRightInset;
  obj.consumeBottomInset = consumeBottomInset;
  obj.legacyTopInsetBehavior = useLegacyBehavior;
  return jsx(_default, obj);

});
  closure_8 = forwardRefResult;
  forwardRefResult.displayName = "ScreenStackHeaderConfig";
  closure_9 = function ScreenStackHeaderBackButtonImage() {
  var arg0;

  let jsx;
  let jsx2;
  const element = { type: "back", style: closure_14.headerSubview, synchronousShadowStateUpdatesEnabled: closure_1.default.experiment.synchronousHeaderSubviewUpdatesEnabled, children: null };
  const obj1 = { resizeMode: "center", fadeDuration: 0 };
  ({ jsx, jsx: jsx2 } = closure_6);
  const Image = closure_0.Image;
  HermesBuiltin.arraySpread(obj1, arg0);
  element.children = jsx2(Image, obj1);
  return jsx(closure_7, element);

};
  closure_10 = function ScreenStackHeaderRightView() {
  var arg0;

  const style = arg0.style;
  const obj = {};
  const jsx = closure_6.jsx;
  HermesBuiltin.arraySpread(obj, HermesBuiltin.arraySpread({}, arg0, Object.assign({ style: 0 })));
  obj.type = "right";
  obj.synchronousShadowStateUpdatesEnabled = closure_1.default.experiment.synchronousHeaderSubviewUpdatesEnabled;
  const items = [, ];
  items[0] = closure_14.headerSubview;
  items[1] = style;
  obj.style = items;
  return jsx(closure_7, obj);

};
  closure_11 = function ScreenStackHeaderLeftView() {
  var arg0;

  const style = arg0.style;
  const obj = {};
  const jsx = closure_6.jsx;
  HermesBuiltin.arraySpread(obj, HermesBuiltin.arraySpread({}, arg0, Object.assign({ style: 0 })));
  obj.type = "left";
  obj.synchronousShadowStateUpdatesEnabled = closure_1.default.experiment.synchronousHeaderSubviewUpdatesEnabled;
  const items = [, ];
  items[0] = closure_14.headerSubview;
  items[1] = style;
  obj.style = items;
  return jsx(closure_7, obj);

};
  closure_12 = function ScreenStackHeaderCenterView() {
  var arg0;

  const style = arg0.style;
  const obj = {};
  const jsx = closure_6.jsx;
  HermesBuiltin.arraySpread(obj, HermesBuiltin.arraySpread({}, arg0, Object.assign({ style: 0 })));
  obj.type = "center";
  obj.synchronousShadowStateUpdatesEnabled = closure_1.default.experiment.synchronousHeaderSubviewUpdatesEnabled;
  const items = [, ];
  items[0] = closure_14.headerSubviewCenter;
  items[1] = style;
  obj.style = items;
  return jsx(closure_7, obj);

};
  closure_13 = function ScreenStackHeaderSearchBarView() {
  var arg0;

  const obj = {};
  const jsx = closure_6.jsx;
  HermesBuiltin.arraySpread(obj, arg0);
  obj.type = "searchBar";
  obj.synchronousShadowStateUpdatesEnabled = closure_1.default.experiment.synchronousHeaderSubviewUpdatesEnabled;
  obj.style = closure_14.headerSubview;
  return jsx(closure_7, obj);

};
  const StyleSheet = _module1.StyleSheet;
  closure_14 = StyleSheet.create({ headerSubview: { flexDirection: "row", alignItems: "center", justifyContent: "center" }, headerSubviewCenter: { flexDirection: "row", alignItems: "center", justifyContent: "center", flexShrink: 1 }, headerConfig: { position: "absolute", width: "100%", flexDirection: "row", justifyContent: "space-between", alignItems: "Animated" } });
}
