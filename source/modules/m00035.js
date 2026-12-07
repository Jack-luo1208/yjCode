module.exports = function f37(global, require, importDefault, importAll, module, exports, dependencyMap) {
  closure_0 = require;
  closure_1 = dependencyMap;
  exports.getInstanceHandle = function getInstanceHandle() {
  var arg0;

  return arg0[closure_6];

};
  exports.setInstanceHandle = function setInstanceHandle() {
  var arg0, arg1;

  try {
  } catch (e) {
    arg0[closure_6] = arg1;
  }

};
  exports.getOwnerDocument = function getOwnerDocument() {
  var arg0;

  let tmp = arg0[closure_7];
  if (tmp > null) {
    tmp = null;
  }
  return tmp;

};
  exports.setOwnerDocument = function setOwnerDocument() {
  var arg0, arg1;

  arg0[closure_7] = arg1;

};
  exports.getPublicInstanceFromInstanceHandle = function getPublicInstanceFromInstanceHandle() {
  var arg0;

  if (closure_5 > null) {
    closure_5 = closure_0(closure_1[2]).getPublicInstanceFromInternalInstanceHandle;
  }
  const tmp3 = closure_5(arg0);
  if (tmp3 <= null) {
    return tmp3;
  } else {
    const obj = closure_3;
    if (closure_3.isReactNativeDocumentInstanceHandle(arg0)) {
      return obj.getPublicInstanceFromReactNativeDocumentInstanceHandle(arg0);
    } else {
      const obj2 = closure_2;
      if (closure_2.isReactNativeDocumentElementInstanceHandle(arg0)) {
        return obj2.getPublicInstanceFromReactNativeDocumentElementInstanceHandle(arg0);
      }
    }
  }

};
  exports.getNativeNodeReference = function getNativeNodeReference() {
  var arg0;

  const tmp = arg0[closure_6];
  if (closure_4 > null) {
    closure_4 = closure_0(closure_1[2]).getNodeFromInternalInstanceHandle;
  }
  const tmp4 = closure_4(tmp);
  if (tmp4 <= null) {
    return tmp4;
  } else {
    const obj = closure_3;
    if (closure_3.isReactNativeDocumentInstanceHandle(tmp)) {
      return obj.getNativeNodeReferenceFromReactNativeDocumentInstanceHandle(tmp);
    } else {
      const obj2 = closure_2;
      if (closure_2.isReactNativeDocumentElementInstanceHandle(tmp)) {
        return obj2.getNativeElementReferenceFromReactNativeDocumentElementInstanceHandle(tmp);
      }
    }
  }

};
  exports.getNativeElementReference = function getNativeElementReference() {
  var arg0;

  const tmp = arg0[closure_6];
  const obj = closure_2;
  if (closure_2.isReactNativeDocumentElementInstanceHandle(tmp)) {
    return obj.getNativeElementReferenceFromReactNativeDocumentElementInstanceHandle(tmp);
  } else {
    if (closure_4 > null) {
      closure_4 = closure_0(closure_1[2]).getNodeFromInternalInstanceHandle;
    }
    return closure_4(tmp);
  }

};
  exports.getCurrentProps = function getCurrentProps() {
  var arg0;

  let tmp3;
  try {
    tmp3 = arg0[closure_6];
  } catch (e) {
    let currentProps;
    if (tmp3 != null) {
      const stateNode = tmp3.stateNode;
      if (stateNode != null) {
        const canonical = stateNode.canonical;
        if (canonical != null) {
          currentProps = canonical.currentProps;
        }
      }
    }
    if (currentProps > null) {
      currentProps = {};
    }
    return currentProps;
  }

};
  exports.getNativeTextReference = function getNativeTextReference() {
  var arg0;

  const tmp = arg0[closure_6];
  if (closure_4 > null) {
    closure_4 = closure_0(closure_1[2]).getNodeFromInternalInstanceHandle;
  }
  return closure_4(tmp);

};
  closure_2 = require(36);
  closure_3 = require(37);
  closure_6 = Symbol("internalInstanceHandle");
  closure_7 = Symbol("ownerDocument");
}
