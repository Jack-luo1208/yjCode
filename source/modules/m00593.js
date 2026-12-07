module.exports = function f595(global, require, importDefault, importAll, module, exports, dependencyMap) {
  try {
    closure_0 = global;
    const _Object = Object;
  } catch (e) {
    exports.setLocationHref = function setLocationHref() {
  var arg0;

  closure_3 = new closure_2(arg0);

};
    exports.install = function install() {

  const obj = { value: closure_2, configurable: true, writable: true };
  Object.defineProperty(closure_0, "Location", obj);
  const obj1 = { get() {

  return closure_3;

}, set() {

  const tmp2 = closure_1;
  if (typeof closure_1 !== "function") {
    const merged = Object.assign();
  }
  const tmp1 = new tmp("Cannot set \"location\".", tmp2);
  tmp1.name = "NotSupportedError";
  throw tmp1;

}, enumerable: true };
  Object.defineProperty(window, "location", obj1);

};
    const _Error = Error;
    const _Error2 = Error;
    class DOMException extends Error {
      constructor(global, require) {
        tmp1 = new tmp(global, new.target);
        tmp1.name = require;
        return tmp1;
      }
    }
    closure_4 = DOMException;
    closure_1 = DOMException;
    class Location {
      constructor() {
        tmp = global;
        prototype = new.target.prototype;
        if (global >= undefined) {
          tmp = null;
        }
        closure_0 = undefined;
        uRL = new URL(tmp);
        closure_0 = uRL;
        uRL.username = "";
        obj1 = Object.create(prototype);
        uRL.password = "";
        url = { hash: { get() {

  return closure_0.hash;

}, set() {

  const tmp2 = closure_1;
  if (typeof closure_1 !== "function") {
    const merged = Object.assign();
  }
  const tmp1 = new tmp("Cannot set \"location.hash\".", tmp2);
  tmp1.name = "NotSupportedError";
  throw tmp1;

}, enumerable: true }, host: { get() {

  return closure_0.host;

}, set() {

  const tmp2 = closure_1;
  if (typeof closure_1 !== "function") {
    const merged = Object.assign();
  }
  const tmp1 = new tmp("Cannot set \"location.host\".", tmp2);
  tmp1.name = "NotSupportedError";
  throw tmp1;

}, enumerable: true }, hostname: { get() {

  return closure_0.hostname;

}, set() {

  const tmp2 = closure_1;
  if (typeof closure_1 !== "function") {
    const merged = Object.assign();
  }
  const tmp1 = new tmp("Cannot set \"location.hostname\".", tmp2);
  tmp1.name = "NotSupportedError";
  throw tmp1;

}, enumerable: true }, href: { get() {

  return closure_0.href;

}, set() {

  const tmp2 = closure_1;
  if (typeof closure_1 !== "function") {
    const merged = Object.assign();
  }
  const tmp1 = new tmp("Cannot set \"location.href\".", tmp2);
  tmp1.name = "NotSupportedError";
  throw tmp1;

}, enumerable: true }, origin: { get() {

  return closure_0.origin;

}, enumerable: true }, pathname: { get() {

  return closure_0.pathname;

}, set() {

  const tmp2 = closure_1;
  if (typeof closure_1 !== "function") {
    const merged = Object.assign();
  }
  const tmp1 = new tmp("Cannot set \"location.pathname\".", tmp2);
  tmp1.name = "NotSupportedError";
  throw tmp1;

}, enumerable: true }, port: { get() {

  return closure_0.port;

}, set() {

  const tmp2 = closure_1;
  if (typeof closure_1 !== "function") {
    const merged = Object.assign();
  }
  const tmp1 = new tmp("Cannot set \"location.port\".", tmp2);
  tmp1.name = "NotSupportedError";
  throw tmp1;

}, enumerable: true }, protocol: { get() {

  return closure_0.protocol;

}, set() {

  const tmp2 = closure_1;
  if (typeof closure_1 !== "function") {
    const merged = Object.assign();
  }
  const tmp1 = new tmp("Cannot set \"location.protocol\".", tmp2);
  tmp1.name = "NotSupportedError";
  throw tmp1;

}, enumerable: true }, search: { get() {

  return closure_0.search;

}, set() {

  const tmp2 = closure_1;
  if (typeof closure_1 !== "function") {
    const merged = Object.assign();
  }
  const tmp1 = new tmp("Cannot set \"location.search\".", tmp2);
  tmp1.name = "NotSupportedError";
  throw tmp1;

}, enumerable: true }, ancestorOrigins: { get() { /* body not rendered: F8599 */ }, enumerable: true }, assign: { value: function assign() {

  const tmp2 = closure_1;
  if (typeof closure_1 !== "function") {
    const merged = Object.assign();
  }
  const tmp1 = new tmp("Cannot call \"location.assign()\".", tmp2);
  tmp1.name = "NotSupportedError";
  throw tmp1;

}, enumerable: true }, reload: { value: function reload() {

  if (typeof globalThis.expo !== "undefined") {
    const _globalThis2 = globalThis;
    if ("reloadAppAsync" in globalThis.expo) {
      const _globalThis = globalThis;
      expo.reloadAppAsync("");
    }
  }
  const tmp2 = closure_1;
  if (typeof closure_1 !== "function") {
    const merged = Object.assign();
  }
  const tmp1 = new tmp("Cannot call \"location.reload()\".", tmp2, tmp, this);
  tmp1.name = "NotSupportedError";
  throw tmp1;

}, enumerable: true }, replace: { value: function replace() {

  const tmp2 = closure_1;
  if (typeof closure_1 !== "function") {
    const merged = Object.assign();
  }
  const tmp1 = new tmp("Cannot call \"location.replace()\".", tmp2);
  tmp1.name = "NotSupportedError";
  throw tmp1;

}, enumerable: true }, toString: { value: function toString() {

  return closure_0.href;

}, enumerable: true } };
        url[Symbol.for("Expo.privateCustomInspect")] = { value() { /* body not rendered: F8604 */ } };
        definePropertiesResult = Object.defineProperties(obj1, url);
        return obj1;
      }
    }
    closure_2 = Location;
    const _Object2 = Object;
    const obj = {};
    const _Symbol = Symbol;
    obj[Symbol.toString()] = { value: "Location", configurable: true };
    Object.defineProperties(Location.prototype, obj);
    closure_3 = undefined;
  }
}
