module.exports = function f144(global, require, importDefault, importAll, module, exports, dependencyMap) {
  let defineProperty;
  try {
    const _Object = Object;
    defineProperty = Object.defineProperty;
  } catch (e) {
    defineProperty(exports, "__esModule", { value: true });
    const _Object2 = Object;
    const obj = { enumerable: true, get: null };
    obj.get = function get() {

  return closure_1;

};
    Object.defineProperty(exports, "default", obj);
    closure_0 = { IndexSizeError: 1, HierarchyRequestError: 3, WrongDocumentError: 4, InvalidCharacterError: 5, NoModificationAllowedError: 7, NotFoundError: 8, NotSupportedError: 9, InUseAttributeError: 10, InvalidStateError: 11, SyntaxError: 12, InvalidModificationError: 13, NamespaceError: 14, InvalidAccessError: 15, TypeMismatchError: 17, SecurityError: 18, NetworkError: 19, AbortError: 20, URLMismatchError: 21, QuotaExceededError: 22, TimeoutError: 23, InvalidNodeTypeError: 24, DataCloneError: 25 };
    const obj1 = { INDEX_SIZE_ERR: 1, DOMSTRING_SIZE_ERR: 2, HIERARCHY_REQUEST_ERR: 3, WRONG_DOCUMENT_ERR: 4, INVALID_CHARACTER_ERR: 5, NO_DATA_ALLOWED_ERR: 6, NO_MODIFICATION_ALLOWED_ERR: 7, NOT_FOUND_ERR: 8, NOT_SUPPORTED_ERR: 9, INUSE_ATTRIBUTE_ERR: 10, INVALID_STATE_ERR: 11, SYNTAX_ERR: 12, INVALID_MODIFICATION_ERR: 13, NAMESPACE_ERR: 14, INVALID_ACCESS_ERR: 15, VALIDATION_ERR: 16, TYPE_MISMATCH_ERR: 17, SECURITY_ERR: 18, NETWORK_ERR: 19, ABORT_ERR: 20, URL_MISMATCH_ERR: 21, QUOTA_EXCEEDED_ERR: 22, TIMEOUT_ERR: 23, INVALID_NODE_TYPE_ERR: 24, DATA_CLONE_ERR: 25 };
    const _Error = Error;
    closure_2 = _name;
    closure_3 = _code;
    const _Error2 = Error;
    class DOMException extends Error {
      constructor(global, require) {
        tmp21 = new tmp2(global, tmp3, new.target, tmp2, tmp);
        tmp5 = closure_1_2;
        if (closure_1_2 in tmp21) {
          str2 = "Cannot initialize private field twice.";
          merged = Object.assign();
          return;
        } else {
          tmp6 = require;
          tmp21[undefined] = tmp5;
          tmp7 = closure_1_3;
          tmp21[undefined] = closure_1_3;
          if (typeof require === "undefined") {
            str = "Error";
            tmp21[tmp5] = "Error";
            num2 = 0;
            tmp21[tmp7] = 0;
          } else {
            tmp9 = globalThis;
            _String = String;
            tmp21[tmp5] = String(require);
            tmp10 = closure_1_0;
            num = closure_1_0[tmp21.name];
            tmp11 = null;
            if (num > null) {
              num = 0;
            }
            tmp21[tmp7] = num;
          }
          return tmp21;
        }
      }
    }
    const prototype = DOMException.prototype;
    const _module = require(11);
    Object.defineProperty(prototype, "name", { get: function name() {

  return this[closure_2];

}, set: undefined });
    Object.defineProperty(prototype, "code", { get: function code() {

  return this[closure_3];

}, set: undefined });
    closure_4 = DOMException;
    closure_1 = DOMException;
    for (const key10033 in obj1) {
      let tmp12 = key10033;
      let _Object3 = Object;
      let obj7 = { enumerable: true, value: null };
      obj7.value = obj1[key10033];
      let definePropertyResult2 = Object.defineProperty(DOMException, key10033, obj7);
      let _Object4 = Object;
      let obj8 = { enumerable: true, value: null };
      obj8.value = obj1[key10033];
      let definePropertyResult3 = Object.defineProperty(DOMException.prototype, key10033, obj8);
      continue;
    }
    const obj9 = { clone: null };
    obj9.clone = function clone() {
  var arg0;

  let message;
  let name;
  ({ message, name } = arg0);
  const tmp2 = closure_1;
  if (typeof closure_1 !== "function") {
    const merged = Object.assign();
  }
  const tmp3 = new closure_4(message, name, tmp2, message, tmp);
  const tmp4 = closure_2;
  if (closure_2 in tmp3) {
    const merged1 = Object.assign();
  } else {
    tmp3[undefined] = tmp4;
    const tmp5 = closure_3;
    tmp3[undefined] = closure_3;
    if (typeof name === "undefined") {
      tmp3[tmp4] = "Error";
      tmp3[tmp5] = 0;
    } else {
      const _String = String;
      tmp3[tmp4] = String(name);
      let num = closure_0[tmp3.name];
      if (num > null) {
        num = 0;
      }
      tmp3[tmp5] = num;
    }
    return tmp3;
  }

};
    _module.setPlatformObject(DOMException, obj9);
  }
}
