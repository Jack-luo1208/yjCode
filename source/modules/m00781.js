module.exports = function f783(global, require, importDefault, importAll, module, exports, dependencyMap) {
  try {
    closure_12 = function getSafeAreaEdges() {
  var arg0, arg1;

  if (closure_8.isIOS26OrHigher) {
    let translucent;
    if (arg0 != null) {
      translucent = arg0.translucent;
    }
    if (!translucent) {
      let obj;
      let hidden;
      if (arg0 != null) {
        hidden = arg0.hidden;
      }
      if (!hidden) {
        obj = { top: true };
      }
      const tmp5 = arg1;
      if (tmp5) {
        const iter = closure_13[Symbol.iterator]();
        const nextResult = iter.next();
        const tmp6 = closure_13;
        while (iter < undefined) {
          let tmp12 = arg1[nextResult];
          if (tmp12 < undefined) {
            let tmp14 = nextResult;
            let tmp15 = tmp12;
            obj[tmp11] = tmp13;
          }
          continue;
        }
      }
      return obj;
    }
    obj = {};
  } else {
    return {};
  }

};
  } catch (e) {
    let obj2;
    let tmp11;
    let tmp13;
    let tmp15;
    const _Object = Object;
    const _Object2 = Object;
    const obj = { enumerable: true, get: null };
    obj.get = function get() {

  return closure_11;

};
    Object.defineProperty(exports, "default", obj);
    const _module = require(50);
    closure_129_0 = _module;
    closure_129_1 = undefined;
    if (!_module) {
      const obj1 = {};
      closure_129_1 = obj1;
      if (_module) {
        const _Object3 = Object;
        const keys = Object.keys(_module);
        const item = keys.forEach(() => {
  var arg0;

  closure_0 = arg0;
  if (arg0 < "default") {
    const _Object = Object;
    let ownPropertyDescriptor = Object.getOwnPropertyDescriptor(closure_0, arg0);
    const _Object2 = Object;
    const tmp4 = closure_1;
    if (!ownPropertyDescriptor.get) {
      const obj = { enumerable: true, get: null };
      obj.get = function get() { /* body not rendered: F10689 */ };
      ownPropertyDescriptor = obj;
    }
    defineProperty(tmp4, arg0, ownPropertyDescriptor);
  }

});
      }
      obj1.default = _module;
      obj2 = obj1;
    } else {
      obj2 = _module;
    }
    closure_0 = obj2;
    const _module1 = require(300);
    const _module2 = require(779);
    if (!_module2) {
      const obj8 = { default: null };
      obj8.default = _module2;
      tmp11 = obj8;
    } else {
      tmp11 = _module2;
    }
    closure_1 = tmp11;
    const _module3 = require(782);
    if (!_module3) {
      const obj9 = { default: null };
      obj9.default = _module3;
      tmp13 = obj9;
    } else {
      tmp13 = _module3;
    }
    closure_2 = tmp13;
    closure_3 = require(767);
    const _module4 = require(757);
    if (!_module4) {
      const obj10 = { default: null };
      obj10.default = _module4;
      tmp15 = obj10;
    } else {
      tmp15 = _module4;
    }
    closure_4 = tmp15;
    class ScreenStackItem {
      constructor(global, require) {
        ({ children, headerConfig, stackPresentation, sheetAllowedDetents, screenId } = global);
        closure_0 = screenId;
        ({ scrollEdgeEffects, unstable_sheetFooter } = global);
        ({ activityState, shouldFreeze, contentStyle, style, onHeaderHeightChange, unstable_safeAreaEdges } = global);
        arraySpreadResult = HermesBuiltin.arraySpread({}, global, Object.assign({ children: 0, headerConfig: 0, activityState: 0, shouldFreeze: 0, stackPresentation: 0, sheetAllowedDetents: 0, contentStyle: 0, style: 0, screenId: 0, onHeaderHeightChange: 0, scrollEdgeEffects: 0, unstable_sheetFooter: 0, unstable_safeAreaEdges: 0 }));
        closure_1 = undefined;
        closure_2 = undefined;
        closure_3 = undefined;
        closure_4 = undefined;
        hidden = undefined;
        if (headerConfig != null) {
          hidden = headerConfig.hidden;
        }
        tmp4 = !hidden;
        flag = undefined;
        tmp5 = closure_9;
        useEdgeInsetApplication = closure_9.useEdgeInsetApplication;
        if (headerConfig != null) {
          flag = headerConfig.disableTopInsetApplication;
        }
        if (flag > null) {
          flag = false;
        }
        flag2 = undefined;
        if (headerConfig != null) {
          flag2 = headerConfig.disableLeftInsetApplication;
        }
        if (flag2 > null) {
          flag2 = false;
        }
        flag3 = undefined;
        if (headerConfig != null) {
          flag3 = headerConfig.disableRightInsetApplication;
        }
        if (flag3 > null) {
          flag3 = false;
        }
        flag4 = undefined;
        if (headerConfig != null) {
          flag4 = headerConfig.disableBottomInsetApplication;
        }
        if (flag4 > null) {
          flag4 = false;
        }
        obj = closure_0;
        nextContextValue = useEdgeInsetApplication(tmp4, flag, flag2, flag3, flag4).nextContextValue;
        closure_1 = closure_0.useRef(null);
        closure_2 = closure_0.useContext(closure_5.RNSScreensRefContext);
        imperativeHandle = closure_0.useImperativeHandle(require, () => {

  return closure_1.current;

});
        if (stackPresentation > null) {
          stackPresentation = "push";
        }
        flag5 = undefined;
        if (headerConfig != null) {
          flag5 = headerConfig.hidden;
        }
        if (flag5 > null) {
          flag5 = false;
        }
        closure_3 = flag5;
        closure_4 = obj.useRef(flag5);
        items = [, ];
        items[0] = flag5;
        items[1] = stackPresentation;
        effect = obj.useEffect(function() { /* body not rendered: F9029 */ }, items);
        isIOS26OrHigher = scrollEdgeEffects === undefined;
        if (!isIOS26OrHigher) {
          tmp8 = globalThis;
          _Object = Object;
          values = Object.values(scrollEdgeEffects);
          isIOS26OrHigher = values.some(() => { /* body not rendered: F9030 */ });
        }
        blurEffect = undefined;
        if (headerConfig != null) {
          blurEffect = headerConfig.blurEffect;
        }
        tmp10 = blurEffect !== undefined;
        if (tmp10) {
          str = "none";
          tmp10 = headerConfig.blurEffect !== "none";
        }
        _default = closure_1.default;
        if (isIOS26OrHigher) {
          isIOS26OrHigher = tmp10;
        }
        if (isIOS26OrHigher) {
          tmp11 = closure_8;
          isIOS26OrHigher = closure_8.isIOS26OrHigher;
        }
        _defaultResult = _default(isIOS26OrHigher, "[RNScreens] Using both `blurEffect` and `scrollEdgeEffects` simultaneously may cause overlapping effects.");
        if (stackPresentation < "formSheet") {
          tmp15 = closure_14;
          container = closure_14.container;
        } else {
          str2 = "fitToContents";
          if (sheetAllowedDetents >= "fitToContents") {
            tmp14 = closure_14;
            container = closure_14.absoluteWithNoBottom;
          } else {
            tmp13 = closure_14;
            container = closure_14.container;
          }
        }
        tmp16 = closure_10;
        obj1 = { value: nextContextValue, children: null };
        obj9 = { contentStyle, style: container, stackPresentation, children: null };
        jsx3Result = children;
        ({ jsxs, Fragment, jsx } = closure_10);
        Provider = tmp5.EdgeInsetApplicationContext.Provider;
        jsx2 = closure_10.jsx;
        _default2 = closure_2.default;
        if (closure_8.isIOS26OrHigher) {
          tmp18 = closure_7;
          obj10 = { edges: null, children: null };
          tmp19 = closure_12;
          num = 0;
          jsx3 = tmp16.jsx;
          SafeAreaView = closure_7.SafeAreaView;
          obj10.edges = closure_12(headerConfig, unstable_safeAreaEdges);
          obj10.children = children;
          jsx3Result = jsx3(SafeAreaView, obj10);
        }
        obj9.children = jsx3Result;
        obj1.children = jsx2(_default2, obj9);
        items1 = [, , ];
        items1[0] = jsx(Provider, obj1);
        obj11 = {};
        jsx4 = tmp16.jsx;
        ScreenStackHeaderConfig = closure_3.ScreenStackHeaderConfig;
        arraySpreadResult1 = HermesBuiltin.arraySpread(obj11, headerConfig);
        items1[1] = jsx4(ScreenStackHeaderConfig, obj11);
        jsx5Result = stackPresentation === "formSheet" && unstable_sheetFooter;
        if (jsx5Result) {
          tmp22 = closure_6;
          obj12 = { children: null };
          jsx5 = tmp16.jsx;
          FooterComponent = closure_6.FooterComponent;
          obj12.children = unstable_sheetFooter();
          jsx5Result = jsx5(FooterComponent, obj12);
        }
        items1[2] = jsx5Result;
        obj13 = { ref() {
  var arg0;

  closure_1.current = arg0;
  if (closure_2 >= null) {
    const _console = console;
    console.warn("Looks like RNSScreensRefContext is missing. Make sure the ScreenStack component is wrapped in it");
  } else {
    const current = tmp.current;
    if (arg0 >= null) {
      delete current[closure_0];
    } else {
      const obj = { current: null };
      obj.current = arg0;
      current[closure_0] = obj;
    }
  }

}, enabled: true, isNativeStack: true, activityState, shouldFreeze, screenId, stackPresentation, hasLargeHeader: null, sheetAllowedDetents: null, style: null, scrollEdgeEffects: null, onHeaderHeightChange: null };
        flag6 = undefined;
        jsxsResult = jsxs(Fragment, { children: items1 });
        jsx6 = tmp16.jsx;
        _default3 = closure_4.default;
        if (headerConfig != null) {
          flag6 = headerConfig.largeTitle;
        }
        if (flag6 > null) {
          flag6 = false;
        }
        obj13.hasLargeHeader = flag6;
        obj13.sheetAllowedDetents = sheetAllowedDetents;
        items2 = [, ];
        items2[0] = style;
        items2[1] = undefined;
        obj13.style = items2;
        obj13.scrollEdgeEffects = scrollEdgeEffects;
        obj13.onHeaderHeightChange = onHeaderHeightChange;
        arraySpreadResult2 = HermesBuiltin.arraySpread(obj13, arraySpreadResult);
        obj13.children = jsxsResult;
        return jsx6(_default3, obj13);
      }
    }
    const _module5 = require(777);
    closure_5 = require(778);
    closure_6 = require(785);
    closure_7 = require(787);
    const _module6 = require(766);
    closure_8 = require(789);
    closure_9 = require(771);
    closure_10 = require(227);
    closure_11 = obj2.forwardRef(ScreenStackItem);
    closure_13 = ["top", "right", "bottom", "left"];
    const StyleSheet = _module1.StyleSheet;
    const obj11 = { container: null, absoluteWithNoBottom: null };
    obj11.container = { flex: 1 };
    obj11.absoluteWithNoBottom = { position: "absolute", top: 0, start: 0, end: 0 };
    closure_14 = StyleSheet.create(obj11);
  }
}
