module.exports = function f178(global, require, importDefault, importAll, module, exports, dependencyMap) {
  let tmp4;
  let tmp6;
  closure_0 = global;
  const obj = { enumerable: true, get() {

  return closure_5;

} };
  Object.defineProperty(exports, "default", obj);
  const _module = require(177);
  if (!_module) {
    const obj1 = { default: null };
    obj1.default = _module;
    tmp4 = obj1;
  } else {
    tmp4 = _module;
  }
  closure_1 = tmp4;
  const _module1 = require(22);
  if (!_module1) {
    const obj4 = { default: null };
    obj4.default = _module1;
    tmp6 = obj4;
  } else {
    tmp6 = _module1;
  }
  closure_2 = tmp6;
  closure_3 = require(179).default;
  closure_4 = require(180);
  closure_6 = undefined;
  class BlobManager {
    static createFromParts(global, require) {
      defaultResult = closure_1_2.default(closure_1_1.default, "NativeBlobModule is available.");
      replaced = "xxxxxxxx-xxxx-4xxx-yxxx-xxxxxxxxxxxx".replace(/[xy]/g, function() { /* body not rendered: F7918 */ });
      mapped = global.map(function() {
  var arg0;

  if (!(arg0 instanceof ArrayBuffer)) {
    const _ArrayBuffer = ArrayBuffer;
    if (!ArrayBuffer.isView(arg0)) {
      if (arg0 instanceof closure_3) {
        const obj1 = { data: null, type: "blob" };
        obj1.data = arg0.data;
        return obj1;
      } else {
        const obj = { data: null, type: "string" };
        const _String = String;
        obj.data = String(arg0);
        return obj;
      }
    }
  }
  const error = new Error("Creating blobs from 'ArrayBuffer' and 'ArrayBufferView' are not supported");
  throw error;

});
      _default = closure_1_1.default;
      reduced = mapped.reduce(() => {
  var arg0, arg1;

  if (arg1.type >= "string") {
    const _encodeURI = encodeURI;
    return arg0 + closure_0.unescape(encodeURI(arg1.data)).length;
  } else {
    return arg0 + arg1.data.size;
  }

}, 0);
      fromParts = _default.createFromParts(mapped, replaced);
      obj = { blobId: replaced, offset: 0, size: reduced, type: null, lastModified: null };
      str = "";
      tmp5 = closure_1_6;
      createFromOptions = closure_1_6.createFromOptions;
      if (require) {
        str = require.type;
      }
      obj.type = str;
      if (require) {
        lastModified = require.lastModified;
      } else {
        tmp6 = globalThis;
        _Date = Date;
        lastModified = Date.now();
      }
      obj.lastModified = lastModified;
      return createFromOptions(obj);
    }
    static createFromOptions(global) {
      registerResult = closure_1_4.register(global.blobId);
      _Object = Object;
      assign = Object.assign;
      data = global;
      obj1 = Object.create(closure_1_3.prototype);
      if (global.__collector > null) {
        obj = {};
        tmp5 = obj;
        tmp6 = global;
        arraySpreadResult = HermesBuiltin.arraySpread(obj, global);
        obj2 = closure_1_0;
        result = null;
        if (closure_1_0.__blobCollectorProvider != null) {
          result = obj2.__blobCollectorProvider(tmp8);
        }
        obj.__collector = result;
        data = obj;
      }
      return assign(obj1, { data });
    }
    static release(global) {
      tmp = closure_1_1;
      defaultResult = closure_1_2.default(closure_1_1.default, "NativeBlobModule is available.");
      unregisterResult = closure_1_4.unregister(global);
      if (closure_1_4.has(global)) {
        return;
      } else {
        _default = tmp.default;
        releaseResult = _default.release(global);
        return;
      }
    }
    static addNetworkingHandler() {
      defaultResult = closure_1_2.default(closure_1_1.default, "NativeBlobModule is available.");
      _default = closure_1_1.default;
      addNetworkingHandlerResult = _default.addNetworkingHandler();
      return;
    }
    static addWebSocketHandler(global) {
      defaultResult = closure_1_2.default(closure_1_1.default, "NativeBlobModule is available.");
      _default = closure_1_1.default;
      addWebSocketHandlerResult = _default.addWebSocketHandler(global);
      return;
    }
    static removeWebSocketHandler(global) {
      defaultResult = closure_1_2.default(closure_1_1.default, "NativeBlobModule is available.");
      _default = closure_1_1.default;
      result = _default.removeWebSocketHandler(global);
      return;
    }
    static sendOverSocket(global, require) {
      defaultResult = closure_1_2.default(closure_1_1.default, "NativeBlobModule is available.");
      _default = closure_1_1.default;
      sendOverSocketResult = _default.sendOverSocket(global.data, require);
      return;
    }
  }
  closure_6 = BlobManager;
  BlobManager.isAvailable = tmp4.default;
  closure_5 = BlobManager;
}
