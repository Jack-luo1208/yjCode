module.exports = function f503(global, require, importDefault, importAll, module, exports, dependencyMap) {
  let defineProperty;
  try {
    const _Object = Object;
    defineProperty = Object.defineProperty;
  } catch (e) {
    defineProperty(exports, "__esModule", { value: true });
    const _Object2 = Object;
    const obj = { enumerable: true, get: null };
    obj.get = function get() {

  return closure_7;

};
    Object.defineProperty(exports, "default", obj);
    ({ currentCentroidXOfTouchesChangedAfter: closure_0, currentCentroidYOfTouchesChangedAfter: closure_1, previousCentroidXOfTouchesChangedAfter: closure_2, previousCentroidYOfTouchesChangedAfter: closure_3, currentCentroidX: closure_4, currentCentroidY: closure_5 } = require(502).default);
    const obj1 = { _initializeGestureState: null, _updateGestureStateOnMove: null, create: null };
    obj1._initializeGestureState = function _initializeGestureState() { /* body not rendered: F4416 */ };
    obj1._updateGestureStateOnMove = function _updateGestureStateOnMove() {
  var arg0, arg1;

  arg0.numberActiveTouches = arg1.numberActiveTouches;
  arg0.moveX = closure_0(arg1, arg0._accountsForMovesUpTo);
  arg0.moveY = closure_1(arg1, arg0._accountsForMovesUpTo);
  const _accountsForMovesUpTo = arg0._accountsForMovesUpTo;
  const tmp = closure_2(arg1, _accountsForMovesUpTo);
  const tmp2 = closure_0(arg1, _accountsForMovesUpTo);
  const sum = arg0.dx + (tmp2 - tmp);
  const tmp3 = closure_3(arg1, _accountsForMovesUpTo);
  const sum1 = arg0.dy + (closure_1(arg1, _accountsForMovesUpTo) - tmp3);
  const diff = arg1.mostRecentTimeStamp - arg0._accountsForMovesUpTo;
  arg0.vx = (sum - arg0.dx) / diff;
  arg0.vy = (sum1 - arg0.dy) / diff;
  arg0.dx = sum;
  arg0.dy = sum1;
  arg0._accountsForMovesUpTo = arg1.mostRecentTimeStamp;

};
    obj1.create = function create() { /* body not rendered: F4418 */ };
    closure_6 = obj1;
    closure_7 = obj1;
  }
}
