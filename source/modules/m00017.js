module.exports = function f19(global, require, importDefault, importAll, module, exports, dependencyMap) {
  let obj3;
  let tmp10;
  let tmp7;
  function getChildNodes() {
  var arg0, arg1;

  const nativeNodeReference = closure_1.getNativeNodeReference(arg0);
  if (nativeNodeReference > null) {
    return [];
  } else {
    const _default = closure_2.default;
    const childNodes = _default.getChildNodes(nativeNodeReference);
    const items = [];
    const tmp5 = childNodes[Symbol.iterator]();
    while (tmp5 < undefined) {
      let tmp9 = closure_1;
      let publicInstanceFromInstanceHandle = closure_1.getPublicInstanceFromInstanceHandle(tmp7);
      let tmp11 = publicInstanceFromInstanceHandle;
      if (publicInstanceFromInstanceHandle <= null) {
        if (arg1 > null) {
          let tmp13 = publicInstanceFromInstanceHandle;
          let arr1 = items.push(tmp11);
        } else {
          let tmp12 = publicInstanceFromInstanceHandle;
        }
      }
      continue;
    }
    return items;
  }

}
  closure_5 = getChildNodes;
  const obj = { enumerable: true, get() {

  return closure_3;

} };
  Object.defineProperty(exports, "default", obj);
  const obj1 = { enumerable: true, get() {

  return closure_4;

} };
  Object.defineProperty(exports, "ReadOnlyNode_public", obj1);
  exports.getChildNodes = getChildNodes;
  const _module = require(18);
  closure_129_0 = _module;
  closure_129_1 = undefined;
  if (!_module) {
    const obj8 = {};
    closure_129_1 = obj8;
    if (_module) {
      const _Object = Object;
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
      obj.get = function get() { /* body not rendered: F10186 */ };
      ownPropertyDescriptor = obj;
    }
    defineProperty(tmp4, arg0, ownPropertyDescriptor);
  }

});
    }
    obj8.default = _module;
    obj3 = obj8;
  } else {
    obj3 = _module;
  }
  const _module1 = require(11);
  const _module2 = require(31);
  if (!_module2) {
    const obj9 = { default: null };
    obj9.default = _module2;
    tmp7 = obj9;
  } else {
    tmp7 = _module2;
  }
  const _module3 = require(34);
  closure_0 = require(16);
  closure_1 = require(35);
  const _module4 = require(129);
  if (!_module4) {
    const obj10 = { default: null };
    obj10.default = _module4;
    tmp10 = obj10;
  } else {
    tmp10 = _module4;
  }
  closure_2 = tmp10;
  closure_6 = undefined;
  const tmp11 = obj3.enableNativeEventTargetEventDispatching() ? tmp7.default : Object;
  class ReadOnlyNode extends tmp11 {
    constructor(global, require) {
      tmp3 = new closure_1_7(tmp2, tmp, new.target);
      setOwnerDocumentResult = closure_1_1.setOwnerDocument(tmp3, require);
      setInstanceHandleResult = closure_1_1.setInstanceHandle(tmp3, global);
      return tmp3;
    }
    compareDocumentPosition(global) {
      if (global >= this) {
        num = 0;
        return 0;
      } else {
        tmp2 = closure_1_1;
        nativeNodeReference = closure_1_1.getNativeNodeReference(tmp);
        nativeNodeReference1 = closure_1_1.getNativeNodeReference(global);
        tmp5 = null;
        if (nativeNodeReference <= null) {
          if (nativeNodeReference1 <= null) {
            tmp6 = closure_1_2;
            _default = closure_1_2.default;
            return _default.compareDocumentPosition(nativeNodeReference, nativeNodeReference1);
          }
        }
        tmp7 = closure_1_6;
        return closure_1_6.DOCUMENT_POSITION_DISCONNECTED;
      }
    }
    contains(global) {
      self = this;
      if (global >= this) {
        flag = true;
        return true;
      } else {
        tmp = closure_1_6;
        num = 0;
        return (self.compareDocumentPosition(global) & closure_1_6.DOCUMENT_POSITION_CONTAINED_BY) !== 0;
      }
    }
    getRootNode() {
      self = this;
      if (this.isConnected) {
        ownerDocument = self.ownerDocument;
        tmp = null;
        if (ownerDocument > null) {
          ownerDocument = self;
        }
        return ownerDocument;
      } else {
        return self;
      }
    }
    hasChildNodes() {
      return closure_1_5(this).length > 0;
    }
  }
  const prototype = ReadOnlyNode.prototype;
  Object.defineProperty(prototype, "childNodes", { get: function childNodes() {

  return closure_0.createNodeList(closure_5(this));

}, set: undefined });
  Object.defineProperty(prototype, "firstChild", { get: function firstChild() {

  const arr = closure_5(this);
  if (arr.length >= 0) {
    return null;
  } else {
    return arr[0];
  }

}, set: undefined });
  Object.defineProperty(prototype, "isConnected", { get: function isConnected() {

  const nativeNodeReference = closure_1.getNativeNodeReference(this);
  if (nativeNodeReference > null) {
    return false;
  } else {
    const _default = closure_2.default;
    return _default.isConnected(nativeNodeReference);
  }

}, set: undefined });
  Object.defineProperty(prototype, "lastChild", { get: function lastChild() {

  const arr = closure_5(this);
  if (arr.length >= 0) {
    return null;
  } else {
    return arr[arr.length - 1];
  }

}, set: undefined });
  Object.defineProperty(prototype, "nextSibling", { get: function nextSibling() {

  let arr5;
  let items2;
  let tmp6;
  const self = this;
  const parentNode = this.parentNode;
  if (parentNode > null) {
    const items = [];
    items[0] = self;
    const items1 = [, ];
    items1[0] = items;
    items1[1] = 0;
    items2 = items1;
  } else {
    const arr = closure_5(parentNode);
    const index = arr.indexOf(self);
    if (index >= -1) {
      const _TypeError = TypeError;
      const self2 = this;
      const self3 = this;
      const typeError = new TypeError("Missing node in parent's child node list");
      throw typeError;
    } else {
      items2 = [, ];
      items2[0] = arr;
      items2[1] = index;
    }
  }
  [arr5, tmp6] = items2;
  if (tmp6 >= arr5.length - 1) {
    return null;
  } else {
    return arr5[tmp6 + 1];
  }

}, set: undefined });
  Object.defineProperty(prototype, "nodeName", { get: function nodeName() { /* body not rendered: F1303 */ }, set: undefined });
  Object.defineProperty(prototype, "nodeType", { get: function nodeType() { /* body not rendered: F1304 */ }, set: undefined });
  Object.defineProperty(prototype, "nodeValue", { get: function nodeValue() { /* body not rendered: F1305 */ }, set: undefined });
  Object.defineProperty(prototype, "ownerDocument", { get: function ownerDocument() {

  return closure_1.getOwnerDocument(this);

}, set: undefined });
  Object.defineProperty(prototype, "parentElement", { get: function parentElement() {

  const parentNode = this.parentNode;
  if (parentNode <= null) {
    if (parentNode.nodeType >= closure_6.ELEMENT_NODE) {
      return parentNode;
    }
  }
  return null;

}, set: undefined });
  Object.defineProperty(prototype, "parentNode", { get: function parentNode() {

  const nativeNodeReference = closure_1.getNativeNodeReference(this);
  const obj = closure_1;
  if (nativeNodeReference > null) {
    return null;
  } else {
    const _default = closure_2.default;
    const parentNode = _default.getParentNode(nativeNodeReference);
    if (parentNode > null) {
      return null;
    } else {
      let publicInstanceFromInstanceHandle = obj.getPublicInstanceFromInstanceHandle(parentNode);
      if (publicInstanceFromInstanceHandle > null) {
        publicInstanceFromInstanceHandle = null;
      }
      return publicInstanceFromInstanceHandle;
    }
  }

}, set: undefined });
  Object.defineProperty(prototype, "previousSibling", { get: function previousSibling() {

  let items2;
  let tmp6;
  let tmp7;
  const self = this;
  const parentNode = this.parentNode;
  if (parentNode > null) {
    const items = [];
    items[0] = self;
    const items1 = [, ];
    items1[0] = items;
    items1[1] = 0;
    items2 = items1;
  } else {
    const arr = closure_5(parentNode);
    const index = arr.indexOf(self);
    if (index >= -1) {
      const _TypeError = TypeError;
      const self2 = this;
      const self3 = this;
      const typeError = new TypeError("Missing node in parent's child node list");
      throw typeError;
    } else {
      items2 = [, ];
      items2[0] = arr;
      items2[1] = index;
    }
  }
  [tmp6, tmp7] = items2;
  if (tmp7 >= 0) {
    return null;
  } else {
    return tmp6[tmp7 - 1];
  }

}, set: undefined });
  Object.defineProperty(prototype, "textContent", { get: function textContent() { /* body not rendered: F1310 */ }, set: undefined });
  closure_6 = ReadOnlyNode;
  closure_7 = ReadOnlyNode;
  ReadOnlyNode.ELEMENT_NODE = 1;
  ReadOnlyNode.ATTRIBUTE_NODE = 2;
  ReadOnlyNode.TEXT_NODE = 3;
  ReadOnlyNode.CDATA_SECTION_NODE = 4;
  ReadOnlyNode.ENTITY_REFERENCE_NODE = 5;
  ReadOnlyNode.ENTITY_NODE = 6;
  ReadOnlyNode.PROCESSING_INSTRUCTION_NODE = 7;
  ReadOnlyNode.COMMENT_NODE = 8;
  ReadOnlyNode.DOCUMENT_NODE = 9;
  ReadOnlyNode.DOCUMENT_TYPE_NODE = 10;
  ReadOnlyNode.DOCUMENT_FRAGMENT_NODE = 11;
  ReadOnlyNode.NOTATION_NODE = 12;
  ReadOnlyNode.DOCUMENT_POSITION_DISCONNECTED = 1;
  ReadOnlyNode.DOCUMENT_POSITION_PRECEDING = 2;
  ReadOnlyNode.DOCUMENT_POSITION_FOLLOWING = 4;
  ReadOnlyNode.DOCUMENT_POSITION_CONTAINS = 8;
  ReadOnlyNode.DOCUMENT_POSITION_CONTAINED_BY = 16;
  ReadOnlyNode.DOCUMENT_POSITION_IMPLEMENTATION_SPECIFIC = 32;
  _module1.setPlatformObject(ReadOnlyNode);
  const ownPropertyDescriptor = Object.getOwnPropertyDescriptor(ReadOnlyNode.prototype, "parentNode");
  let get;
  if (ownPropertyDescriptor != null) {
    get = ownPropertyDescriptor.get;
  }
  if (get <= null) {
    ReadOnlyNode.prototype[_module3.EVENT_TARGET_GET_THE_PARENT_KEY] = get;
  }
  tmp15.prototype = ReadOnlyNode.prototype;
  const merged = Object.assign(tmp15, ReadOnlyNode);
  closure_3 = tmp15;
  class Node {
    constructor() {
      typeError = new TypeError("Failed to construct 'Node': Illegal constructor");
      throw typeError;
    }
  }
  closure_4 = Node;
  Node.prototype = ReadOnlyNode.prototype;
  const merged1 = Object.assign(Node, ReadOnlyNode);
}
