module.exports = function f704(global, require, importDefault, importAll, module, exports, dependencyMap) {
  const obj = { enumerable: true, get() {

  return closure_0;

} };
  Object.defineProperty(exports, "NATIVE_ACTION", obj);
  const obj1 = { enumerable: true, get() {

  return closure_1;

} };
  Object.defineProperty(exports, "NATIVE_ACTION_RESULT", obj1);
  const obj8 = { enumerable: true, get() {

  return closure_2;

} };
  Object.defineProperty(exports, "DOM_EVENT", obj8);
  const obj9 = { enumerable: true, get() {

  return closure_3;

} };
  Object.defineProperty(exports, "MATCH_CONTENTS_EVENT", obj9);
  const obj10 = { enumerable: true, get() {

  return closure_4;

} };
  Object.defineProperty(exports, "REGISTER_DOM_IMPERATIVE_HANDLE_PROPS", obj10);
  const obj11 = { enumerable: true, get() {

  return closure_5;

} };
  Object.defineProperty(exports, "DOM_READY", obj11);
  const obj12 = { enumerable: true, get() {

  return closure_6;

} };
  Object.defineProperty(exports, "getInjectEventScript", obj12);
  exports.getInjectBodySizeObserverScript = function getInjectBodySizeObserverScript() {

  return ";(function observeDocumentBodySize() {\n  if (window.ReactNativeWebView == null) {\n    throw new Error(\n      'window.ReactNativeWebView is not defined. This script should only be injected in a WebView environment.'\n    );\n  }\n\n  function registerObserver() {\n    new ResizeObserver(entries => {\n      const { width, height } = entries[0].contentRect;\n      window.ReactNativeWebView.postMessage(JSON.stringify({\n        type: '" + closure_3 + "',\n        data: {\n          width,\n          height,\n        },\n      }));\n    })\n    .observe(document.body);\n    window.ReactNativeWebView.postMessage(JSON.stringify({\n      type: '" + closure_3 + "',\n      data: {\n        width: document.body.clientWidth,\n        height: document.body.clientHeight,\n      },\n    }));\n  }\n\n  if (document.readyState !== 'loading') {\n    registerObserver();\n    return;\n  }\n  window.addEventListener('DOMContentLoaded', () => {\n    registerObserver();\n  });\n  })();\n  true;";

};
  closure_0 = "$$native_action";
  closure_1 = "$$native_action_result";
  closure_2 = "$$dom_event";
  closure_3 = "$$match_contents_event";
  closure_4 = "$$register_dom_imperative_handle_props";
  closure_5 = "$$dom_ready";
  closure_6 = function getInjectEventScript() {
  var arg0;

  const obj = { detail: arg0 };
  return ";(function() {\n  try {\n  window.dispatchEvent(new CustomEvent(\"" + closure_2 + "\"," + JSON.stringify(obj) + "));\n  } catch (e) {}\n  })();\n  true;";

};
}
