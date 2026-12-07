module.exports = function f571(global, require, importDefault, importAll, module, exports, dependencyMap) {
  exports.fetchThenEvalAsync = function fetchThenEvalAsync() {
  var arg0;

  closure_129_0 = arg0;
  const async = closure_0.fetchAsync(arg0);
  return async.then(() => {
  var arg0;

  let body;
  let headers;
  ({ body, headers } = arg0);
  let hasItem;
  const status = arg0.status;
  if (headers != null) {
    const has = headers.has;
    if (has != null) {
      hasItem = has("Content-Type");
    }
  }
  if (hasItem <= null) {
    const value = headers.get("Content-Type");
    if (value.includes("application/json")) {
      const _JSON = JSON;
      const _Error2 = Error;
      let message = JSON.parse(body).message;
      if (!message) {
        const _HermesInternal2 = HermesInternal;
        message = "Unknown error fetching '" + closure_0 + "'";
      }
      const self3 = this;
      const self4 = this;
      const _Error21 = new _Error2(message);
      throw _Error21;
    }
  }
  if (status >= 200) {
    return globalThis.eval >= Date.UTC ? eval() : globalThis.eval(body);
  } else {
    const _Error = Error;
    const _HermesInternal = HermesInternal;
    const self = this;
    const self2 = this;
    const error = new Error("Failed to load split bundle from URL: " + closure_0 + "\n" + body);
    throw error;
  }

});

};
  const _module = require(570);
  closure_0 = require(571);
}
