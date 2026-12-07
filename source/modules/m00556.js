module.exports = function f558(global, require, importDefault, importAll, module, exports, dependencyMap) {
  try {
    const _Object = Object;
  } catch (e) {
    const _Object2 = Object;
    const obj = { enumerable: true, get: null };
    obj.get = function get() {

  return closure_3;

};
    Object.defineProperty(exports, "FetchResponse", obj);
    const _module = require(290);
    closure_0 = require(557);
    const NativeResponse = _module.ExpoFetchModule.NativeResponse;
    const _Symbol = Symbol;
    const SymbolResult = Symbol("FetchResponse.state");
    closure_1 = SymbolResult;
    class Body {
      constructor(global) {
        merged = Object.assign({ streamingState: "none", stream: null, consumed: false, detach: null });
        merged.cloned = global.cloned;
        return merged;
      }
      readAsBuffer() {
        return BUILTIN_58(function anon_0_readAsBuffer() { /* body not rendered: F8540 */ }, this, arguments);
      }
    }
    const prototype = Body.prototype;
    Object.defineProperty(prototype, "used", { get: function used() { /* body not rendered: F4597 */ }, set: undefined });
    closure_2 = Body;
    closure_4 = undefined;
    class FetchResponse extends NativeResponse {
      constructor(global) {
        obj = new closure_1_6(tmp3, tmp2, tmp);
        closure_129_0 = obj;
        tmp4 = closure_1_7;
        tmp5 = closure_1_2;
        if (typeof closure_1_2 !== "function") {
          str = "Trying to call a non-function";
          merged = Object.assign();
        }
        obj1 = { body: null, metadata: null };
        merged1 = Object.assign({ streamingState: "none", stream: null, consumed: false, detach: null });
        merged1.cloned = false;
        obj1.body = merged1;
        obj[tmp4] = obj1;
        obj.bodyStreamClosed = false;
        obj.bodyStreamController = null;
        obj.abortReason = undefined;
        obj.finalize = function finalize() {

  closure_0.removeListener("readyForJSFinalization", closure_0.finalize);
  closure_0.abortCleanupFunction();
  closure_0.removeAllListeners("didReceiveResponseData");
  closure_0.removeAllListeners("didComplete");
  closure_0.removeAllListeners("didFailWithError");

};
        obj.abortCleanupFunction = global;
        addListenerResult = obj.addListener("readyForJSFinalization", obj.finalize);
        return obj;
      }
      abort(global) {
        tmp = global;
        if (global > null) {
          tmp2 = globalThis;
          DOMException = globalThis.DOMException;
          if (typeof globalThis.DOMException !== "undefined") {
            DOMException2 = globalThis.DOMException;
            self = this;
            str = "AbortError";
            str2 = "The operation was aborted.";
            self2 = this;
            dOMException = new globalThis.DOMException("The operation was aborted.", "AbortError");
          } else {
            _Object = Object;
            _Error = Error;
            self4 = this;
            str3 = "The operation was aborted.";
            self5 = this;
            assign = Object.assign;
            error = new Error("The operation was aborted.");
            tmp6 = error;
            dOMException = assign(error, { name: "AbortError" });
          }
          tmp = dOMException;
        }
        self3 = this;
        this.abortReason = tmp;
        if (this.bodyStreamClosed) {
          return;
        } else {
          flag = true;
          self3.bodyStreamClosed = true;
          bodyStreamController = self3.bodyStreamController;
          if (bodyStreamController <= null) {
            errorResult = bodyStreamController.error(tmp);
          }
        }
        return;
      }
      closeBodyStream(global) {
        if (this.bodyStreamClosed) {
          return;
        } else {
          tmp2 = global;
          flag = true;
          tmp.bodyStreamClosed = true;
          tmp3 = null;
          if (global.desiredSize > null) {
            return;
          } else {
            closeResult = global.close();
          }
        }
        return;
      }
      errorBodyStream(global, require) {
        if (this.bodyStreamClosed) {
          return;
        } else {
          flag = true;
          tmp.bodyStreamClosed = true;
          tmp2 = global;
          tmp3 = require;
          errorResult = global.error(require);
        }
        return;
      }
      enqueueBodyChunk(global, require) {
        if (!this.bodyStreamClosed) {
          tmp = global;
          tmp2 = null;
          if (global.desiredSize <= null) {
            tmp3 = require;
            enqueueResult = global.enqueue(require);
          }
        }
        return;
      }
      blob() {
        return BUILTIN_58(function anon_0_blob() { /* body not rendered: F8545 */ }, this, arguments);
      }
      formData() {
        return BUILTIN_58(function anon_2_formData() { /* body not rendered: F8546 */ }, this, arguments);
      }
      json() {
        return BUILTIN_58(function anon_0_json() { /* body not rendered: F8547 */ }, this, arguments);
      }
      bytes() {
        return BUILTIN_58(function anon_0_bytes() { /* body not rendered: F8548 */ }, this, arguments);
      }
      arrayBuffer() {
        return BUILTIN_58(function anon_0_arrayBuffer() { /* body not rendered: F8549 */ }, this, arguments);
      }
      text() {
        return BUILTIN_58(function anon_0_text() { /* body not rendered: F8550 */ }, this, arguments);
      }
      toString() {
        return "FetchResponse: { status: " + this.status + ", statusText: " + this.statusText + ", url: " + this.url + " }";
      }
      toJSON() {
        obj = { status: this.status, statusText: this.statusText, redirected: this.redirected, url: this.url };
        return obj;
      }
      clone() {
        self = this;
        checkBodyUsedErrorResult = this.checkBodyUsedError("clone");
        tmp3 = this[closure_1_1];
        tmp2 = closure_1_1;
        obj1 = Object.create(closure_1_4.prototype);
        tmp5 = closure_1_2;
        if (typeof closure_1_2 !== "function") {
          str = "Trying to call a non-function";
          merged = Object.assign();
        }
        obj = { body: null, metadata: null };
        merged1 = Object.assign({ streamingState: "none", stream: null, consumed: false, detach: null });
        merged1.cloned = true;
        obj.body = merged1;
        obj7 = { rawHeaders: null, status: self.status, statusText: self.statusText, url: self.url, redirected: self.redirected };
        _rawHeaders = self._rawHeaders;
        obj7.rawHeaders = _rawHeaders.slice();
        obj.metadata = obj7;
        definePropertyResult = Object.defineProperty(obj1, tmp2, { value: obj, configurable: true, writable: true });
        if (self.body <= null) {
          body2 = tmp3.body;
          detach = body2.detach;
          if (detach <= null) {
            detachResult = detach();
          }
          body = self.body;
          teeResult = body.tee();
          tmp10 = teeResult;
          [obj3, obj4] = teeResult;
          closure_129_0 = tmp3.body;
          closure_129_1 = undefined;
          closure_129_2 = undefined;
          closure_129_3 = undefined;
          closure_129_1 = obj3.getReader();
          flag = false;
          closure_129_2 = false;
          closure_129_3 = false;
          _ReadableStream = ReadableStream;
          obj8 = { pull: null, cancel: null };
          obj8.pull = function pull() {
  var arg0;

  return BUILTIN_58(function anon_0_pull() { /* body not rendered: F10460 */ }, this, arguments);

};
          obj8.cancel = function cancel() {
  var arg0;

  const tmp = closure_2;
  if (!tmp) {
    const tmp2 = closure_3;
    if (!tmp2) {
      closure_2 = true;
      closure_0.consumed = true;
    }
  }
  const cancelResult = closure_1.cancel(arg0);
  cancelResult.catch(function() { /* body not rendered: F10461 */ });

};
          self2 = this;
          self3 = this;
          tmp11 = obj8;
          readableStream = new ReadableStream(obj8, { highWaterMark: 0 });
          closure_130_0 = obj.body;
          closure_130_1 = undefined;
          closure_130_2 = undefined;
          closure_130_3 = undefined;
          closure_130_1 = obj4.getReader();
          closure_130_2 = false;
          closure_130_3 = false;
          _ReadableStream2 = ReadableStream;
          obj9 = { pull: null, cancel: null };
          obj9.pull = function pull() { /* body not rendered: F8537 */ };
          obj9.cancel = function cancel() { /* body not rendered: F8538 */ };
          self4 = this;
          self5 = this;
          tmp13 = obj9;
          readableStream1 = new ReadableStream(obj9, { highWaterMark: 0 });
          tmp15 = readableStream;
          tmp3.body.stream = readableStream;
          tmp3.body.detach = function detach() {

  closure_3 = true;

};
          tmp16 = readableStream1;
          obj.body.stream = readableStream1;
          obj.body.detach = function detach() { /* body not rendered: F8539 */ };
        }
        tmp3.body.cloned = true;
        return obj1;
      }
      checkBodyUsedError(global) {
        body = this[closure_1_1].body;
        if (!body.used) {
          stream = body.stream;
          tmp = null;
          locked = undefined;
          if (stream != null) {
            locked = stream.locked;
          }
          flag = true;
          if (locked < true) {
            return;
          }
        }
        typeError = new TypeError("Failed to execute '" + global + "' on 'Response': Response body is already used.");
        throw typeError;
      }
    }
    const prototype2 = FetchResponse.prototype;
    closure_7 = SymbolResult;
    Object.defineProperty(prototype2, "_rawHeaders", { get: function _rawHeaders() {

  const metadata = this[closure_1].metadata;
  let rawHeaders;
  if (metadata != null) {
    rawHeaders = metadata.rawHeaders;
  }
  if (rawHeaders > null) {
    rawHeaders = super_._rawHeaders;
  }
  return rawHeaders;

}, set: undefined });
    Object.defineProperty(prototype2, "status", { get: function status() {

  const metadata = this[closure_1].metadata;
  let status;
  if (metadata != null) {
    status = metadata.status;
  }
  if (status > null) {
    status = super_.status;
  }
  return status;

}, set: undefined });
    Object.defineProperty(prototype2, "statusText", { get: function statusText() {

  const metadata = this[closure_1].metadata;
  let statusText;
  if (metadata != null) {
    statusText = metadata.statusText;
  }
  if (statusText > null) {
    statusText = super_.statusText;
  }
  return statusText;

}, set: undefined });
    Object.defineProperty(prototype2, "url", { get: function url() {

  const metadata = this[closure_1].metadata;
  let url;
  if (metadata != null) {
    url = metadata.url;
  }
  if (url > null) {
    url = super_.url;
  }
  return url;

}, set: undefined });
    Object.defineProperty(prototype2, "redirected", { get: function redirected() {

  const metadata = this[closure_1].metadata;
  let redirected;
  if (metadata != null) {
    redirected = metadata.redirected;
  }
  if (redirected > null) {
    redirected = super_.redirected;
  }
  return redirected;

}, set: undefined });
    Object.defineProperty(prototype2, "type", { get: function type() { /* body not rendered: F4609 */ }, set: undefined });
    Object.defineProperty(prototype2, "body", { get: function body() {

  closure_129_1 = this;
  const body = this[closure_1].body;
  closure_129_0 = body;
  if (body.stream > null) {
    const _ReadableStream = ReadableStream;
    const obj = { start: null, pull: null, cancel: null };
    obj.start = function start() {
  var arg0;

  closure_0 = arg0;
  const obj = closure_1;
  closure_1.bodyStreamController = arg0;
  if (closure_1.abortReason < undefined) {
    obj.bodyStreamClosed = true;
    arg0.error(obj.abortReason);
  } else if (closure_0.streamingState < "completed") {
    obj.addListener("didReceiveResponseData", () => { /* body not rendered: F10463 */ });
    obj.addListener("didComplete", function() { /* body not rendered: F10464 */ });
    obj.addListener("didFailWithError", function() { /* body not rendered: F10465 */ });
  }

};
    obj.pull = function pull() {
  var arg0;

  return BUILTIN_58(function anon_0_pull() { /* body not rendered: F10466 */ }, this, arguments);

};
    obj.cancel = function cancel() {
  var arg0;

  closure_1.bodyStreamClosed = true;
  const tmp = closure_0;
  const obj = closure_1;
  tmp.consumed = true;
  obj.cancelStreaming(String(arg0));

};
    const self = this;
    const self2 = this;
    const readableStream = new ReadableStream(obj, { highWaterMark: 0 });
    body.stream = readableStream;
  }
  return body.stream;

}, set: undefined });
    Object.defineProperty(prototype2, "bodyUsed", { get: function bodyUsed() {

  return this[closure_1].body.used;

}, set: undefined });
    Object.defineProperty(prototype2, "headers", { get: function headers() { /* body not rendered: F4612 */ }, set: undefined });
    Object.defineProperty(prototype2, "ok", { get: function ok() { /* body not rendered: F4613 */ }, set: undefined });
    closure_4 = FetchResponse;
    closure_6 = FetchResponse;
    closure_5 = prototype2;
    closure_3 = FetchResponse;
    const _Object3 = Object;
    const _Symbol2 = Symbol;
    Object.defineProperty(FetchResponse.prototype, Symbol.toStringTag, { value: "Response", configurable: true });
  }
}
