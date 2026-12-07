function Pressability(arg0) {
  const obj = Object.create(new.target.prototype);
  closure_0 = obj;
  obj._eventHandlers = null;
  obj._hoverInDelayTimeout = null;
  obj._hoverOutDelayTimeout = null;
  obj._isHovered = false;
  obj._longPressDelayTimeout = null;
  obj._pressDelayTimeout = null;
  obj._pressOutDelayTimeout = null;
  obj._responderID = null;
  obj._responderRegion = null;
  obj._touchState = "NOT_RESPONDER";
  obj._measureCallback = function _measureCallback() { /* body not rendered: F8076 */ };
  obj.configure(arg0);
  return obj;
}
