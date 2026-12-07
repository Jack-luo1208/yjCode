function f19(arg0, arg1, arg2, arg3, arg4, arg5, arg6) {
  let obj3;
  let tmp10;
  let tmp7;
  function getChildNodes() { /* body not rendered: F1294 */ }
  closure_5 = getChildNodes;
  const obj = { enumerable: true, get() { /* body not rendered: F1295 */ } };
  Object.defineProperty(exports, "default", obj);
  const obj1 = { enumerable: true, get() { /* body not rendered: F1296 */ } };
  Object.defineProperty(exports, "ReadOnlyNode_public", obj1);
  exports.getChildNodes = getChildNodes;
  const _module = require(dependencyMap[0]);
  closure_129_0 = _module;
  closure_129_1 = undefined;
  if (!_module) {
    const obj8 = {};
    closure_129_1 = obj8;
    if (_module) {
      const _Object = Object;
      const keys = Object.keys(_module);
      const item = keys.forEach(() => { /* body not rendered: F7687 */ });
    }
    obj8.default = _module;
    obj3 = obj8;
  } else {
    obj3 = _module;
  }
  const _module1 = require(dependencyMap[1]);
  const _module2 = require(dependencyMap[2]);
  if (!_module2) {
    const obj9 = { default: null };
    obj9.default = _module2;
    tmp7 = obj9;
  } else {
    tmp7 = _module2;
  }
  const _module3 = require(dependencyMap[3]);
  closure_0 = require(dependencyMap[4]);
  closure_1 = require(dependencyMap[5]);
  const _module4 = require(dependencyMap[6]);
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
    constructor(arg0, arg1) {
      tmp3 = new closure_1_7(tmp2, tmp, new.target);
      setOwnerDocumentResult = closure_1_1.setOwnerDocument(tmp3, require);
      setInstanceHandleResult = closure_1_1.setInstanceHandle(tmp3, global);
      return tmp3;
    }
    compareDocumentPosition(arg0) {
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
    contains(arg0) {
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
  Object.defineProperty(prototype, "childNodes", { get: function childNodes() { /* body not rendered: F1298 */ }, set: undefined });
  Object.defineProperty(prototype, "firstChild", { get: function firstChild() { /* body not rendered: F1299 */ }, set: undefined });
  Object.defineProperty(prototype, "isConnected", { get: function isConnected() { /* body not rendered: F1300 */ }, set: undefined });
  Object.defineProperty(prototype, "lastChild", { get: function lastChild() { /* body not rendered: F1301 */ }, set: undefined });
  Object.defineProperty(prototype, "nextSibling", { get: function nextSibling() { /* body not rendered: F1302 */ }, set: undefined });
  Object.defineProperty(prototype, "nodeName", { get: function nodeName() { /* body not rendered: F1303 */ }, set: undefined });
  Object.defineProperty(prototype, "nodeType", { get: function nodeType() { /* body not rendered: F1304 */ }, set: undefined });
  Object.defineProperty(prototype, "nodeValue", { get: function nodeValue() { /* body not rendered: F1305 */ }, set: undefined });
  Object.defineProperty(prototype, "ownerDocument", { get: function ownerDocument() { /* body not rendered: F1306 */ }, set: undefined });
  Object.defineProperty(prototype, "parentElement", { get: function parentElement() { /* body not rendered: F1307 */ }, set: undefined });
  Object.defineProperty(prototype, "parentNode", { get: function parentNode() { /* body not rendered: F1308 */ }, set: undefined });
  Object.defineProperty(prototype, "previousSibling", { get: function previousSibling() { /* body not rendered: F1309 */ }, set: undefined });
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
