function getInjectEventScript(arg0) {
  const obj = { detail: arg0 };
  return ";(function() {\n  try {\n  window.dispatchEvent(new CustomEvent(\"" + closure_1_2 + "\"," + JSON.stringify(obj) + "));\n  } catch (e) {}\n  })();\n  true;";
}
