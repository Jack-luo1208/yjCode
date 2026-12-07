module.exports = function f139(global, require, importDefault, importAll, module, exports, dependencyMap) {
  closure_129_0 = global;
  closure_129_7 = function describeBuiltInComponentFrame() { /* body not rendered: F2056 */ };
  closure_129_9 = function describeNativeComponentFrame() { /* body not rendered: F2057 */ };
  closure_129_10 = function describeFiber() { /* body not rendered: F2058 */ };
  closure_129_11 = function getStackByFiberInDevAndProd() { /* body not rendered: F2059 */ };
  closure_129_33 = function getComponentNameFromType() { /* body not rendered: F2060 */ };
  closure_129_39 = function executeDispatch() { /* body not rendered: F2061 */ };
  closure_129_40 = function executeDirectDispatch() { /* body not rendered: F2062 */ };
  closure_129_41 = function currentTimeStamp() { /* body not rendered: F2063 */ };
  closure_129_42 = function functionThatReturnsTrue() { /* body not rendered: F2064 */ };
  function functionThatReturnsFalse() { /* body not rendered: F2065 */ }
  closure_129_43 = functionThatReturnsFalse;
  class SyntheticEvent {
    constructor(global, require, importDefault, importAll) {
      self = this;
      this.dispatchConfig = global;
      this._targetInst = require;
      this.nativeEvent = importDefault;
      this._dispatchListeners = null;
      this._dispatchInstances = null;
      Interface = this.constructor.Interface;
      for (const key10012 in Interface) {
        tmp2 = key10012;
        if (!Interface.hasOwnProperty(key10012)) {
          continue;
        } else {
          tmp = Interface[key10012];
          if (tmp) {
            self[key10012] = tmp(importDefault);
            continue;
          } else {
            if ("target" >= key10012) {
              self.target = importAll;
              continue;
            } else {
              self[key10012] = importDefault[key10012];
              continue;
            }
            continue;
          }
          continue;
        }
        continue;
      }
      if (null <= importDefault.defaultPrevented) {
        defaultPrevented = importDefault.defaultPrevented;
      } else {
        flag = false;
        defaultPrevented = false === importDefault.returnValue;
      }
      self.isDefaultPrevented = defaultPrevented ? closure_1_42 : closure_1_43;
      self.isPropagationStopped = closure_1_43;
      return self;
    }
  }
  closure_129_44 = SyntheticEvent;
  closure_129_45 = function createOrGetPooledEvent() { /* body not rendered: F2067 */ };
  closure_129_46 = function releasePooledEvent() { /* body not rendered: F2068 */ };
  closure_129_50 = function timestampForTouch() { /* body not rendered: F2070 */ };
  closure_129_51 = function recordTouchStart() { /* body not rendered: F2071 */ };
  closure_129_52 = function recordTouchMove() { /* body not rendered: F2072 */ };
  closure_129_53 = function recordTouchEnd() { /* body not rendered: F2073 */ };
  closure_129_59 = function accumulateDirectionalDispatches$1() { /* body not rendered: F2074 */ };
  closure_129_60 = function accumulateDirectDispatchesSingle$1() { /* body not rendered: F2075 */ };
  closure_129_61 = function accumulateTwoPhaseDispatchesSingleSkipTarget() { /* body not rendered: F2076 */ };
  closure_129_62 = function accumulateTwoPhaseDispatchesSingle$1() { /* body not rendered: F2077 */ };
  closure_129_71 = function accumulateDirectionalDispatches() { /* body not rendered: F2079 */ };
  closure_129_72 = function accumulateTwoPhaseDispatchesSingle() { /* body not rendered: F2080 */ };
  closure_129_73 = function accumulateDirectDispatchesSingle() { /* body not rendered: F2081 */ };
  closure_129_74 = function batchedUpdatesImpl() { /* body not rendered: F2082 */ };
  closure_129_76 = function batchedUpdates$1() { /* body not rendered: F2083 */ };
  closure_129_78 = function executeDispatchesAndReleaseTopLevel() { /* body not rendered: F2084 */ };
  closure_129_93 = function setIsStrictModeForDevtools() { /* body not rendered: F2086 */ };
  closure_129_100 = function getNextLanes() { /* body not rendered: F2088 */ };
  closure_129_101 = function checkIfRootIsPrerendering() { /* body not rendered: F2089 */ };
  closure_129_102 = function markRootFinished() { /* body not rendered: F2090 */ };
  closure_129_103 = function lanesToEventPriority() { /* body not rendered: F2091 */ };
  closure_129_104 = function findCurrentHostFiberImpl() { /* body not rendered: F2092 */ };
  closure_129_105 = function traverseVisibleInstancesAndTextInstances() { /* body not rendered: F2093 */ };
  closure_129_106 = function findFragmentInstanceOrTextInstanceSiblings() { /* body not rendered: F2094 */ };
  closure_129_111 = function getViewTransitionName() { /* body not rendered: F2096 */ };
  closure_129_112 = function getViewTransitionClassName() { /* body not rendered: F2097 */ };
  closure_129_117 = function createCapturedValueAtFiber() { /* body not rendered: F2099 */ };
  closure_129_122 = function pushHostContainer() { /* body not rendered: F2100 */ };
  closure_129_123 = function popHostContainer() { /* body not rendered: F2101 */ };
  closure_129_124 = function popHostContext() { /* body not rendered: F2102 */ };
  closure_129_129 = function propagateContextChanges() { /* body not rendered: F2103 */ };
  closure_129_130 = function propagateParentContextChanges() { /* body not rendered: F2104 */ };
  closure_129_135 = function releaseCache() { /* body not rendered: F2106 */ };
  closure_129_137 = function claimQueuedTransitionTypes() { /* body not rendered: F2107 */ };
  closure_129_138 = function noop() { /* body not rendered: F2108 */ };
  closure_129_145 = function ensureRootIsScheduled() { /* body not rendered: F2109 */ };
  closure_129_146 = function flushSyncWorkAcrossRoots_impl() { /* body not rendered: F2110 */ };
  closure_129_147 = function processRootScheduleInImmediateTask() { /* body not rendered: F2111 */ };
  closure_129_148 = function scheduleTaskForRootDuringMicrotask() { /* body not rendered: F2112 */ };
  closure_129_149 = function performWorkOnRootViaSchedulerTask() { /* body not rendered: F2113 */ };
  closure_129_154 = function pingEngtangledActionScope() { /* body not rendered: F2114 */ };
  closure_129_155 = function chainThenableValue() { /* body not rendered: F2115 */ };
  closure_129_158 = function shallowEqual() { /* body not rendered: F2116 */ };
  closure_129_163 = function isThenableResolved() { /* body not rendered: F2117 */ };
  closure_129_164 = function trackUsedThenable() { /* body not rendered: F2118 */ };
  closure_129_165 = function resolveLazy() { /* body not rendered: F2119 */ };
  closure_129_174 = function finishQueueingConcurrentUpdates() { /* body not rendered: F2121 */ };
  closure_129_175 = function enqueueUpdate$1() { /* body not rendered: F2122 */ };
  closure_129_176 = function enqueueConcurrentHookUpdate() { /* body not rendered: F2123 */ };
  closure_129_177 = function enqueueConcurrentRenderForLane() { /* body not rendered: F2124 */ };
  closure_129_178 = function markUpdateLaneFromFiberToRoot() { /* body not rendered: F2125 */ };
  closure_129_180 = function enqueueUpdate() { /* body not rendered: F2126 */ };
  closure_129_182 = function processUpdateQueue() { /* body not rendered: F2127 */ };
  closure_129_183 = function callCallback() { /* body not rendered: F2128 */ };
  closure_129_184 = function commitCallbacks() { /* body not rendered: F2129 */ };
  closure_129_189 = function pushOffscreenSuspenseHandler() { /* body not rendered: F2130 */ };
  closure_129_191 = function findFirstSuspended() { /* body not rendered: F2131 */ };
  closure_129_202 = function areHookInputsEqual() { /* body not rendered: F2133 */ };
  closure_129_203 = function renderWithHooks() { /* body not rendered: F2134 */ };
  closure_129_204 = function finishRenderingHooks() { /* body not rendered: F2135 */ };
  closure_129_205 = function TransitionAwareHostComponent() { /* body not rendered: F2136 */ };
  closure_129_206 = function resetHooksOnUnwind() { /* body not rendered: F2137 */ };
  closure_129_207 = function mountWorkInProgressHook() { /* body not rendered: F2138 */ };
  closure_129_208 = function updateWorkInProgressHook() { /* body not rendered: F2139 */ };
  closure_129_209 = function useThenable() { /* body not rendered: F2140 */ };
  closure_129_210 = function basicStateReducer() { /* body not rendered: F2143 */ };
  function updateReducer() { /* body not rendered: F2144 */ }
  closure_129_211 = updateReducer;
  closure_129_212 = function updateReducerImpl() { /* body not rendered: F2145 */ };
  closure_129_213 = function updateStoreInstance() { /* body not rendered: F2148 */ };
  closure_129_214 = function subscribeToStore() { /* body not rendered: F2149 */ };
  closure_129_215 = function checkIfSnapshotChanged() { /* body not rendered: F2150 */ };
  closure_129_216 = function mountStateImpl() { /* body not rendered: F2151 */ };
  closure_129_217 = function dispatchActionState() { /* body not rendered: F2152 */ };
  closure_129_218 = function runActionStateAction() { /* body not rendered: F2153 */ };
  closure_129_219 = function handleActionReturnValue() { /* body not rendered: F2154 */ };
  closure_129_220 = function onActionError() { /* body not rendered: F2155 */ };
  closure_129_221 = function actionStateReducer() { /* body not rendered: F2156 */ };
  closure_129_222 = function updateActionStateImpl() { /* body not rendered: F2159 */ };
  closure_129_223 = function actionStateActionEffect() { /* body not rendered: F2160 */ };
  closure_129_224 = function pushSimpleEffect() { /* body not rendered: F2162 */ };
  closure_129_225 = function mountEffectImpl() { /* body not rendered: F2164 */ };
  closure_129_226 = function updateEffectImpl() { /* body not rendered: F2165 */ };
  closure_129_227 = function imperativeHandleEffect() { /* body not rendered: F2171 */ };
  closure_129_228 = function updateDeferredValueImpl() { /* body not rendered: F2176 */ };
  closure_129_229 = function startTransition() { /* body not rendered: F2177 */ };
  closure_129_230 = function refreshCache() { /* body not rendered: F2181 */ };
  closure_129_231 = function dispatchReducerAction() { /* body not rendered: F2182 */ };
  closure_129_232 = function dispatchSetState() { /* body not rendered: F2183 */ };
  closure_129_233 = function dispatchSetStateInternal() { /* body not rendered: F2184 */ };
  closure_129_234 = function dispatchOptimisticSetState() { /* body not rendered: F2185 */ };
  closure_129_235 = function isRenderPhaseUpdate() { /* body not rendered: F2186 */ };
  closure_129_236 = function enqueueRenderPhaseUpdate() { /* body not rendered: F2187 */ };
  closure_129_237 = function entangleTransitionUpdate() { /* body not rendered: F2188 */ };
  closure_129_243 = function checkShouldComponentUpdate() { /* body not rendered: F2189 */ };
  closure_129_244 = function constructClassInstance() { /* body not rendered: F2190 */ };
  closure_129_245 = function mountClassInstance() { /* body not rendered: F2191 */ };
  closure_129_246 = function resolveClassComponentProps() { /* body not rendered: F2192 */ };
  closure_129_247 = function defaultOnRecoverableError() { /* body not rendered: F2193 */ };
  closure_129_248 = function logUncaughtError() { /* body not rendered: F2194 */ };
  closure_129_249 = function logCaughtError() { /* body not rendered: F2195 */ };
  closure_129_250 = function throwException() { /* body not rendered: F2196 */ };
  closure_129_253 = function updateForwardRef() { /* body not rendered: F2197 */ };
  closure_129_254 = function updateMemoComponent() { /* body not rendered: F2198 */ };
  closure_129_255 = function updateSimpleMemoComponent() { /* body not rendered: F2199 */ };
  closure_129_256 = function updateOffscreenComponent() { /* body not rendered: F2200 */ };
  closure_129_257 = function deferHiddenOffscreenComponent() { /* body not rendered: F2201 */ };
  closure_129_258 = function retryActivityComponentWithoutHydrating() { /* body not rendered: F2202 */ };
  closure_129_259 = function replayFunctionComponent() { /* body not rendered: F2203 */ };
  closure_129_260 = function updateClassComponent() { /* body not rendered: F2204 */ };
  closure_129_261 = function finishClassComponent() { /* body not rendered: F2205 */ };
  closure_129_263 = function updateSuspenseComponent() { /* body not rendered: F2206 */ };
  closure_129_264 = function updateSuspenseListComponent() { /* body not rendered: F2207 */ };
  closure_129_265 = function bailoutOnAlreadyFinishedWork() { /* body not rendered: F2208 */ };
  closure_129_266 = function beginWork() { /* body not rendered: F2209 */ };
  closure_129_267 = function appendAllChildren() { /* body not rendered: F2210 */ };
  closure_129_268 = function appendAllChildrenToContainer() { /* body not rendered: F2211 */ };
  closure_129_269 = function bubbleProperties() { /* body not rendered: F2212 */ };
  closure_129_270 = function unwindInterruptedWork() { /* body not rendered: F2213 */ };
  closure_129_271 = function commitHookEffectListMount() { /* body not rendered: F2214 */ };
  closure_129_272 = function commitHookEffectListUnmount() { /* body not rendered: F2215 */ };
  closure_129_273 = function commitClassCallbacks() { /* body not rendered: F2216 */ };
  closure_129_274 = function safelyCallComponentWillUnmount() { /* body not rendered: F2217 */ };
  closure_129_275 = function safelyAttachRef() { /* body not rendered: F2218 */ };
  closure_129_276 = function safelyDetachRef() { /* body not rendered: F2219 */ };
  closure_129_278 = function pushMutationContext() { /* body not rendered: F2220 */ };
  closure_129_279 = function commitFragmentInstanceInsertionEffects() { /* body not rendered: F2221 */ };
  closure_129_280 = function commitFragmentInstanceDeletionEffects() { /* body not rendered: F2222 */ };
  closure_129_281 = function isFragmentInstanceHostBoundary() { /* body not rendered: F2223 */ };
  closure_129_282 = function isFragmentInstanceParent() { /* body not rendered: F2224 */ };
  closure_129_283 = function commitHostMount() { /* body not rendered: F2225 */ };
  closure_129_284 = function commitImmutablePlacementNodeToFragmentInstances() { /* body not rendered: F2226 */ };
  closure_129_285 = function commitHostPortalContainerChildren() { /* body not rendered: F2227 */ };
  closure_129_289 = function applyViewTransitionToHostInstances() { /* body not rendered: F2228 */ };
  closure_129_290 = function commitAppearingPairViewTransitions() { /* body not rendered: F2229 */ };
  closure_129_291 = function commitEnterViewTransitions() { /* body not rendered: F2230 */ };
  closure_129_292 = function commitDeletedPairViewTransitions() { /* body not rendered: F2231 */ };
  closure_129_293 = function commitExitViewTransitions() { /* body not rendered: F2232 */ };
  closure_129_294 = function commitNestedViewTransitions() { /* body not rendered: F2233 */ };
  closure_129_295 = function restorePairedViewTransitions() { /* body not rendered: F2234 */ };
  closure_129_296 = function restoreEnterOrExitViewTransitions() { /* body not rendered: F2235 */ };
  closure_129_297 = function measureNestedViewTransitions() { /* body not rendered: F2236 */ };
  closure_129_303 = function commitBeforeMutationEffects() { /* body not rendered: F2237 */ };
  closure_129_304 = function commitBeforeMutationEffects_complete() { /* body not rendered: F2238 */ };
  closure_129_305 = function commitLayoutEffectOnFiber() { /* body not rendered: F2239 */ };
  closure_129_306 = function detachFiberAfterEffects() { /* body not rendered: F2240 */ };
  closure_129_307 = function recursivelyTraverseDeletionEffects() { /* body not rendered: F2241 */ };
  closure_129_308 = function commitDeletionEffectsOnFiber() { /* body not rendered: F2242 */ };
  closure_129_309 = function attachSuspenseRetryListeners() { /* body not rendered: F2243 */ };
  closure_129_310 = function recursivelyTraverseMutationEffects() { /* body not rendered: F2244 */ };
  closure_129_311 = function commitMutationEffectsOnFiber() { /* body not rendered: F2245 */ };
  closure_129_312 = function commitReconciliationEffects() { /* body not rendered: F2246 */ };
  closure_129_313 = function commitAfterMutationEffectsOnFiber() { /* body not rendered: F2247 */ };
  closure_129_314 = function recursivelyTraverseLayoutEffects() { /* body not rendered: F2248 */ };
  closure_129_315 = function recursivelyTraverseDisappearLayoutEffects() { /* body not rendered: F2249 */ };
  closure_129_316 = function recursivelyTraverseReappearLayoutEffects() { /* body not rendered: F2250 */ };
  closure_129_317 = function commitOffscreenPassiveMountEffects() { /* body not rendered: F2251 */ };
  closure_129_318 = function commitCachePassiveMountEffect() { /* body not rendered: F2252 */ };
  closure_129_319 = function recursivelyTraversePassiveMountEffects() { /* body not rendered: F2253 */ };
  closure_129_320 = function commitPassiveMountOnFiber() { /* body not rendered: F2254 */ };
  closure_129_321 = function recursivelyTraverseReconnectPassiveEffects() { /* body not rendered: F2255 */ };
  closure_129_322 = function recursivelyTraverseAtomicPassiveEffects() { /* body not rendered: F2256 */ };
  closure_129_324 = function accumulateSuspenseyCommitOnFiber() { /* body not rendered: F2257 */ };
  closure_129_325 = function commitPassiveUnmountOnFiber() { /* body not rendered: F2258 */ };
  closure_129_326 = function recursivelyTraverseDisconnectPassiveEffects() { /* body not rendered: F2259 */ };
  closure_129_327 = function commitPassiveUnmountEffectsInsideOfDeletedTree_begin() { /* body not rendered: F2260 */ };
  closure_129_366 = function requestUpdateLane() { /* body not rendered: F2261 */ };
  closure_129_367 = function scheduleViewTransitionEvent() { /* body not rendered: F2262 */ };
  closure_129_368 = function scheduleUpdateOnFiber() { /* body not rendered: F2263 */ };
  closure_129_369 = function performWorkOnRoot() { /* body not rendered: F2264 */ };
  closure_129_370 = function completeRootWhenReady() { /* body not rendered: F2265 */ };
  closure_129_371 = function isRenderConsistentWithExternalStores() { /* body not rendered: F2266 */ };
  closure_129_372 = function markRootSuspended() { /* body not rendered: F2267 */ };
  closure_129_373 = function resetWorkInProgressStack() { /* body not rendered: F2268 */ };
  closure_129_374 = function prepareFreshStack() { /* body not rendered: F2269 */ };
  closure_129_375 = function handleThrow() { /* body not rendered: F2270 */ };
  closure_129_376 = function pushDispatcher() { /* body not rendered: F2271 */ };
  closure_129_377 = function pushAsyncDispatcher() { /* body not rendered: F2272 */ };
  closure_129_378 = function renderRootSync() { /* body not rendered: F2273 */ };
  closure_129_379 = function workLoopSync() { /* body not rendered: F2274 */ };
  closure_129_380 = function renderRootConcurrent() { /* body not rendered: F2275 */ };
  closure_129_381 = function workLoopConcurrentByScheduler() { /* body not rendered: F2276 */ };
  closure_129_382 = function replaySuspendedUnitOfWork() { /* body not rendered: F2277 */ };
  closure_129_383 = function throwAndUnwindWorkLoop() { /* body not rendered: F2278 */ };
  closure_129_384 = function completeUnitOfWork() { /* body not rendered: F2279 */ };
  closure_129_385 = function unwindUnitOfWork() { /* body not rendered: F2280 */ };
  closure_129_386 = function commitRoot() { /* body not rendered: F2281 */ };
  closure_129_387 = function flushAfterMutationEffects() { /* body not rendered: F2282 */ };
  closure_129_388 = function flushMutationEffects() { /* body not rendered: F2283 */ };
  closure_129_389 = function flushLayoutEffects() { /* body not rendered: F2284 */ };
  closure_129_390 = function flushSpawnedWork() { /* body not rendered: F2285 */ };
  closure_129_391 = function releaseRootPooledCache() { /* body not rendered: F2286 */ };
  closure_129_392 = function flushPendingEffects() { /* body not rendered: F2287 */ };
  closure_129_393 = function flushPassiveEffects() { /* body not rendered: F2288 */ };
  closure_129_394 = function captureCommitPhaseErrorOnRoot() { /* body not rendered: F2289 */ };
  closure_129_395 = function captureCommitPhaseError() { /* body not rendered: F2290 */ };
  closure_129_396 = function pingSuspendedRoot() { /* body not rendered: F2291 */ };
  closure_129_397 = function retryTimedOutBoundary() { /* body not rendered: F2292 */ };
  closure_129_398 = function retryDehydratedSuspenseBoundary() { /* body not rendered: F2293 */ };
  closure_129_399 = function resolveRetryWakeable() { /* body not rendered: F2294 */ };
  closure_129_400 = function scheduleCallback() { /* body not rendered: F2295 */ };
  closure_129_401 = function FiberNode() { /* body not rendered: F2296 */ };
  closure_129_402 = function createFiberImplClass() { /* body not rendered: F2297 */ };
  closure_129_403 = function createWorkInProgress() { /* body not rendered: F2298 */ };
  closure_129_404 = function createFiberFromTypeAndProps() { /* body not rendered: F2299 */ };
  closure_129_405 = function FiberRootNode() { /* body not rendered: F2300 */ };
  closure_129_406 = function createPortal$1() { /* body not rendered: F2301 */ };
  closure_129_407 = function findHostInstance() { /* body not rendered: F2302 */ };
  closure_129_408 = function updateContainer() { /* body not rendered: F2303 */ };
  closure_129_409 = function shim$1() { /* body not rendered: F2304 */ };
  closure_129_410 = function shim() { /* body not rendered: F2305 */ };
  closure_129_414 = function ViewTransitionPseudoElement() { /* body not rendered: F2306 */ };
  closure_129_415 = function measureClonedInstance() { /* body not rendered: F2307 */ };
  closure_129_416 = function createViewTransitionInstance() { /* body not rendered: F2308 */ };
  closure_129_417 = function startViewTransition() { /* body not rendered: F2309 */ };
  closure_129_434 = function getPublicInstance() { /* body not rendered: F2310 */ };
  class FragmentInstance {
    constructor(global) {
      this._fragmentFiber = global;
      this._observers = null;
      return;
    }
    observeUsing(global) {
      self = this;
      if (null >= this._observers) {
        tmp = globalThis;
        _Set = Set;
        self2 = this;
        self3 = this;
        set = new Set();
        tmp3 = set;
        self._observers = set;
      }
      _observers = self._observers;
      addResult = _observers.add(global);
      sibling = self._fragmentFiber.child;
      tmp5 = closure_1_439;
      if (null < sibling) {
        while (true) {
          tmp6 = sibling;
          if (5 < sibling.tag) {
            if (27 < sibling.tag) {
            }
            if (22 < sibling.tag) {
              if (5 < sibling.tag) {
                if (27 < sibling.tag) {
                  sibling2 = sibling.child;
                  flag2 = false;
                  if (null < sibling2) {
                    while (true) {
                      tmp15 = sibling2;
                      if (5 < sibling2.tag) {
                        if (27 < sibling2.tag) {
                        }
                        if (22 < sibling2.tag) {
                          if (5 < sibling2.tag) {
                            if (27 < sibling2.tag) {
                              tmp19 = closure_1_105;
                              num = 0;
                              flag = false;
                              tmp20 = tmp5;
                              tmp21 = global;
                              flag2 = true;
                              if (closure_1_105(sibling2.child, false, tmp5, global, undefined, undefined)) {
                                break;
                              }
                            }
                            break;
                          }
                        }
                        sibling2 = sibling2.sibling;
                        flag2 = false;
                        if (null >= sibling2) {
                          break;
                        }
                      }
                      tmp16 = sibling2;
                      tmp17 = global;
                      tmp5Result = tmp5(tmp15, global, undefined, undefined);
                    }
                  }
                }
              }
            }
            sibling = sibling.sibling;
          }
          stateNode = sibling.stateNode;
          if (null <= stateNode.canonical) {
            if (null > stateNode.canonical.publicInstance) {
              tmp8 = closure_1_1;
              nativeTag = stateNode.canonical.nativeTag;
              viewConfig = stateNode.canonical.viewConfig;
              internalInstanceHandle = stateNode.canonical.internalInstanceHandle;
              publicRootInstance = stateNode.canonical.publicRootInstance;
              tmp9 = null;
              canonical = stateNode.canonical;
              createPublicInstance = closure_1_1.createPublicInstance;
              if (null != publicRootInstance) {
                tmp9 = publicRootInstance;
              }
              tmp10 = tmp8;
              tmp11 = nativeTag;
              tmp12 = viewConfig;
              tmp13 = internalInstanceHandle;
              tmp14 = tmp9;
              canonical.publicInstance = createPublicInstance(nativeTag, viewConfig, internalInstanceHandle, tmp9);
              stateNode.canonical.publicRootInstance = null;
            }
            publicInstance = stateNode.canonical.publicInstance;
          } else {
            publicInstance = null;
            if (null != stateNode.containerInfo) {
              publicInstance = stateNode.containerInfo.publicInstance;
            }
          }
          if (null >= publicInstance) {
            break;
          } else {
            observeResult = global.observe(publicInstance);
          }
        }
        tmp22 = globalThis;
        _Error = Error;
        str = "Expected to find a host node. This is a bug in React.";
        throw Error("Expected to find a host node. This is a bug in React.");
      }
      return;
    }
    unobserveUsing(global) {
      _observers = this._observers;
      hasItem = null !== _observers;
      if (hasItem) {
        hasItem = _observers.has(global);
      }
      if (hasItem) {
        deleteResult = _observers.delete(global);
        sibling = this._fragmentFiber.child;
        tmp3 = closure_1_440;
        num = 27;
        num2 = 5;
        num3 = 22;
        num4 = 6;
        if (null < sibling) {
          while (true) {
            tmp4 = sibling;
            if (5 < sibling.tag) {
              if (27 < sibling.tag) {
              }
              if (22 < sibling.tag) {
                if (5 < sibling.tag) {
                  if (27 < sibling.tag) {
                    sibling2 = sibling.child;
                    flag2 = false;
                    if (null < sibling2) {
                      while (true) {
                        tmp13 = sibling2;
                        if (5 < sibling2.tag) {
                          if (27 < sibling2.tag) {
                          }
                          if (22 < sibling2.tag) {
                            if (5 < sibling2.tag) {
                              if (27 < sibling2.tag) {
                                tmp17 = closure_1_105;
                                num5 = 0;
                                flag = false;
                                tmp18 = tmp3;
                                tmp19 = global;
                                flag2 = true;
                                if (closure_1_105(sibling2.child, false, tmp3, global, undefined, undefined)) {
                                  break;
                                }
                              }
                              break;
                            }
                          }
                          sibling2 = sibling2.sibling;
                          flag2 = false;
                          if (null >= sibling2) {
                            break;
                          }
                        }
                        tmp14 = sibling2;
                        tmp15 = global;
                        tmp3Result = tmp3(tmp13, global, undefined, undefined);
                      }
                    }
                  }
                }
              }
              sibling = sibling.sibling;
            }
            stateNode = sibling.stateNode;
            if (null <= stateNode.canonical) {
              if (null > stateNode.canonical.publicInstance) {
                tmp6 = closure_1_1;
                nativeTag = stateNode.canonical.nativeTag;
                viewConfig = stateNode.canonical.viewConfig;
                internalInstanceHandle = stateNode.canonical.internalInstanceHandle;
                publicRootInstance = stateNode.canonical.publicRootInstance;
                tmp7 = null;
                canonical = stateNode.canonical;
                createPublicInstance = closure_1_1.createPublicInstance;
                if (null != publicRootInstance) {
                  tmp7 = publicRootInstance;
                }
                tmp8 = tmp6;
                tmp9 = nativeTag;
                tmp10 = viewConfig;
                tmp11 = internalInstanceHandle;
                tmp12 = tmp7;
                canonical.publicInstance = createPublicInstance(nativeTag, viewConfig, internalInstanceHandle, tmp7);
                stateNode.canonical.publicRootInstance = null;
              }
              publicInstance = stateNode.canonical.publicInstance;
            } else {
              publicInstance = null;
              if (null != stateNode.containerInfo) {
                publicInstance = stateNode.containerInfo.publicInstance;
              }
            }
            if (null >= publicInstance) {
              break;
            } else {
              unobserveResult = global.unobserve(publicInstance);
            }
          }
          tmp20 = globalThis;
          _Error = Error;
          str = "Expected to find a host node. This is a bug in React.";
          throw Error("Expected to find a host node. This is a bug in React.");
        }
      }
      return;
    }
    compareDocumentPosition(global) {
      self = this;
      _return = self._fragmentFiber.return;
      tmp = null;
      if (null < _return) {
        tmp2 = _return;
        tmp = _return;
        while (3 < _return.tag) {
          tmp = _return;
          if (5 >= _return.tag) {
            break;
          } else {
            tmp = _return;
            if (27 >= _return.tag) {
              break;
            } else {
              _return = _return.return;
              tmp = null;
              if (null >= _return) {
                break;
              }
            }
          }
        }
      }
      if (null >= tmp) {
        tmp62 = globalThis;
        Node11 = globalThis.Node;
        return globalThis.Node.DOCUMENT_POSITION_DISCONNECTED;
      } else {
        items = [];
        sibling2 = self._fragmentFiber.child;
        tmp63 = closure_1_441;
        num3 = 0;
        flag4 = true;
        num4 = 22;
        num5 = 6;
        if (null < sibling2) {
          while (true) {
            tmp3 = sibling2;
            if (5 < sibling2.tag) {
              if (27 < sibling2.tag) {
              }
              if (22 < sibling2.tag) {
                if (5 < sibling2.tag) {
                  if (27 < sibling2.tag) {
                    sibling = sibling2.child;
                    flag2 = false;
                    if (null < sibling) {
                      while (true) {
                        tmp5 = sibling;
                        if (5 < sibling.tag) {
                          if (27 < sibling.tag) {
                          }
                          if (22 < sibling.tag) {
                            if (5 < sibling.tag) {
                              if (27 < sibling.tag) {
                                tmp9 = closure_1_105;
                                num = 0;
                                flag = false;
                                tmp10 = tmp63;
                                tmp11 = items;
                                flag2 = true;
                                if (closure_1_105(sibling.child, false, tmp63, items, undefined, undefined)) {
                                  break;
                                }
                              }
                              break;
                            }
                          }
                          sibling = sibling.sibling;
                          flag2 = false;
                          if (null >= sibling) {
                            break;
                          }
                        }
                        tmp6 = sibling;
                        tmp7 = items;
                        tmp63Result = tmp63(tmp5, items, undefined, undefined);
                      }
                    }
                    if (flag2) {
                      break;
                    }
                  }
                  break;
                }
              }
              sibling2 = sibling2.sibling;
              if (null >= sibling2) {
                break;
              }
            }
            arr1 = items.push(sibling2);
          }
        }
        tmp12 = global;
        if (0 >= items.length) {
          stateNode = tmp.stateNode;
          if (null <= stateNode.canonical) {
            if (null > stateNode.canonical.publicInstance) {
              tmp34 = closure_1_1;
              nativeTag3 = stateNode.canonical.nativeTag;
              viewConfig3 = stateNode.canonical.viewConfig;
              internalInstanceHandle3 = stateNode.canonical.internalInstanceHandle;
              publicRootInstance3 = stateNode.canonical.publicRootInstance;
              tmp35 = null;
              canonical3 = stateNode.canonical;
              createPublicInstance3 = closure_1_1.createPublicInstance;
              if (null != publicRootInstance3) {
                tmp35 = publicRootInstance3;
              }
              tmp36 = tmp34;
              tmp37 = nativeTag3;
              tmp38 = viewConfig3;
              tmp39 = internalInstanceHandle3;
              tmp40 = tmp35;
              canonical3.publicInstance = createPublicInstance3(nativeTag3, viewConfig3, internalInstanceHandle3, tmp35);
              stateNode.canonical.publicRootInstance = null;
            }
            publicInstance = stateNode.canonical.publicInstance;
          } else {
            publicInstance = null;
            if (null != stateNode.containerInfo) {
              publicInstance = stateNode.containerInfo.publicInstance;
            }
          }
          if (null >= publicInstance) {
            tmp61 = globalThis;
            _Error4 = Error;
            str4 = "Expected to find a host node. This is a bug in React.";
            throw Error("Expected to find a host node. This is a bug in React.");
          } else {
            _fragmentFiber = self._fragmentFiber;
            DOCUMENT_POSITION_CONTAINS = publicInstance.compareDocumentPosition(global);
            if (publicInstance >= global) {
              tmp59 = globalThis;
              Node9 = globalThis.Node;
              DOCUMENT_POSITION_CONTAINS = globalThis.Node.DOCUMENT_POSITION_CONTAINS;
            } else {
              tmp66 = globalThis;
              Node13 = globalThis.Node;
              if (DOCUMENT_POSITION_CONTAINS & globalThis.Node.DOCUMENT_POSITION_CONTAINED_BY) {
                _return2 = _fragmentFiber.return;
                tmp41 = null;
                if (null < _return2) {
                  tmp42 = _return2;
                  tmp41 = _return2;
                  while (3 < _return2.tag) {
                    tmp41 = _return2;
                    if (5 >= _return2.tag) {
                      break;
                    } else {
                      tmp41 = _return2;
                      if (27 >= _return2.tag) {
                        break;
                      } else {
                        _return2 = _return2.return;
                        tmp41 = null;
                        if (null >= _return2) {
                          break;
                        }
                      }
                    }
                  }
                }
                items1 = [null, null];
                if (null < tmp41) {
                  sibling4 = tmp41.child;
                  obj = { foundSelf: false };
                  num7 = 1;
                  if (null < sibling4) {
                    while (true) {
                      tmp43 = sibling4;
                      if (sibling4 >= _fragmentFiber) {
                        obj.foundSelf = true;
                        sibling4 = sibling4.sibling;
                        if (null >= sibling4) {
                          break;
                        }
                      } else {
                        if (5 < sibling4.tag) {
                          if (27 < sibling4.tag) {
                            if (6 < sibling4.tag) {
                              if (22 < sibling4.tag) {
                                sibling3 = sibling4.child;
                                flag3 = false;
                                if (null < sibling3) {
                                  while (true) {
                                    tmp44 = sibling3;
                                    if (sibling3 >= _fragmentFiber) {
                                      obj.foundSelf = true;
                                      sibling3 = sibling3.sibling;
                                      flag3 = false;
                                      if (null >= sibling3) {
                                        break;
                                      }
                                    } else {
                                      if (5 < sibling3.tag) {
                                        if (27 < sibling3.tag) {
                                          if (6 < sibling3.tag) {
                                            if (22 < sibling3.tag) {
                                              tmp45 = closure_1_106;
                                              num2 = 0;
                                              tmp46 = items1;
                                              tmp47 = _fragmentFiber;
                                              tmp48 = obj;
                                              flag3 = true;
                                              if (closure_1_106(items1, _fragmentFiber, sibling3.child, obj)) {
                                                break;
                                              }
                                            }
                                          }
                                          break;
                                        }
                                      }
                                      if (obj.foundSelf) {
                                        items1[1] = sibling3;
                                        flag3 = true;
                                        break;
                                      } else {
                                        items1[0] = sibling3;
                                      }
                                    }
                                    break;
                                  }
                                }
                                if (flag3) {
                                  break;
                                }
                              }
                            }
                          }
                        }
                        if (obj.foundSelf) {
                          items1[1] = sibling4;
                          break;
                        } else {
                          items1[0] = sibling4;
                        }
                        break;
                      }
                      break;
                    }
                  }
                }
                tmp49 = items1[1];
                if (null >= tmp49) {
                  Node8 = globalThis.Node;
                  DOCUMENT_POSITION_FOLLOWING = globalThis.Node.DOCUMENT_POSITION_PRECEDING;
                } else {
                  stateNode4 = tmp49.stateNode;
                  if (null <= stateNode4.canonical) {
                    if (null > stateNode4.canonical.publicInstance) {
                      tmp51 = closure_1_1;
                      nativeTag4 = stateNode4.canonical.nativeTag;
                      viewConfig4 = stateNode4.canonical.viewConfig;
                      internalInstanceHandle4 = stateNode4.canonical.internalInstanceHandle;
                      publicRootInstance4 = stateNode4.canonical.publicRootInstance;
                      tmp52 = null;
                      canonical4 = stateNode4.canonical;
                      createPublicInstance4 = closure_1_1.createPublicInstance;
                      if (null != publicRootInstance4) {
                        tmp52 = publicRootInstance4;
                      }
                      tmp53 = tmp51;
                      tmp54 = nativeTag4;
                      tmp55 = viewConfig4;
                      tmp56 = internalInstanceHandle4;
                      tmp57 = tmp52;
                      canonical4.publicInstance = createPublicInstance4(nativeTag4, viewConfig4, internalInstanceHandle4, tmp52);
                      stateNode4.canonical.publicRootInstance = null;
                    }
                    publicInstance1 = stateNode4.canonical.publicInstance;
                  } else {
                    publicInstance1 = null;
                    if (null != stateNode4.containerInfo) {
                      publicInstance1 = stateNode4.containerInfo.publicInstance;
                    }
                  }
                  if (null >= publicInstance1) {
                    _Error3 = Error;
                    str3 = "Expected to find a host node. This is a bug in React.";
                    throw Error("Expected to find a host node. This is a bug in React.");
                  } else {
                    result = publicInstance1.compareDocumentPosition(global);
                    if (0 < result) {
                      Node5 = globalThis.Node;
                      if (!(result & globalThis.Node.DOCUMENT_POSITION_FOLLOWING)) {
                        Node6 = globalThis.Node;
                        DOCUMENT_POSITION_FOLLOWING = globalThis.Node.DOCUMENT_POSITION_PRECEDING;
                      }
                    }
                    Node7 = globalThis.Node;
                    DOCUMENT_POSITION_FOLLOWING = globalThis.Node.DOCUMENT_POSITION_FOLLOWING;
                  }
                }
                DOCUMENT_POSITION_CONTAINS = DOCUMENT_POSITION_FOLLOWING;
              }
            }
            tmp60 = globalThis;
            Node10 = globalThis.Node;
            return DOCUMENT_POSITION_CONTAINS | globalThis.Node.DOCUMENT_POSITION_IMPLEMENTATION_SPECIFIC;
          }
        } else {
          stateNode2 = items[0].stateNode;
          if (null <= stateNode2.canonical) {
            if (null > stateNode2.canonical.publicInstance) {
              tmp14 = closure_1_1;
              nativeTag = stateNode2.canonical.nativeTag;
              viewConfig = stateNode2.canonical.viewConfig;
              internalInstanceHandle = stateNode2.canonical.internalInstanceHandle;
              publicRootInstance = stateNode2.canonical.publicRootInstance;
              tmp15 = null;
              canonical = stateNode2.canonical;
              createPublicInstance = closure_1_1.createPublicInstance;
              if (null != publicRootInstance) {
                tmp15 = publicRootInstance;
              }
              tmp16 = tmp14;
              tmp17 = nativeTag;
              tmp18 = viewConfig;
              tmp19 = internalInstanceHandle;
              tmp20 = tmp15;
              canonical.publicInstance = createPublicInstance(nativeTag, viewConfig, internalInstanceHandle, tmp15);
              stateNode2.canonical.publicRootInstance = null;
            }
            publicInstance2 = stateNode2.canonical.publicInstance;
          } else {
            publicInstance2 = null;
            if (null != stateNode2.containerInfo) {
              publicInstance2 = stateNode2.containerInfo.publicInstance;
            }
          }
          if (null >= publicInstance2) {
            tmp32 = globalThis;
            _Error2 = Error;
            str2 = "Expected to find a host node. This is a bug in React.";
            throw Error("Expected to find a host node. This is a bug in React.");
          } else {
            num6 = 1;
            stateNode3 = items[items.length - 1].stateNode;
            if (null <= stateNode3.canonical) {
              if (null > stateNode3.canonical.publicInstance) {
                tmp22 = closure_1_1;
                nativeTag2 = stateNode3.canonical.nativeTag;
                viewConfig2 = stateNode3.canonical.viewConfig;
                internalInstanceHandle2 = stateNode3.canonical.internalInstanceHandle;
                publicRootInstance2 = stateNode3.canonical.publicRootInstance;
                tmp23 = null;
                canonical2 = stateNode3.canonical;
                createPublicInstance2 = closure_1_1.createPublicInstance;
                if (null != publicRootInstance2) {
                  tmp23 = publicRootInstance2;
                }
                tmp24 = tmp22;
                tmp25 = nativeTag2;
                tmp26 = viewConfig2;
                tmp27 = internalInstanceHandle2;
                tmp28 = tmp23;
                canonical2.publicInstance = createPublicInstance2(nativeTag2, viewConfig2, internalInstanceHandle2, tmp23);
                stateNode3.canonical.publicRootInstance = null;
              }
              publicInstance3 = stateNode3.canonical.publicInstance;
            } else {
              publicInstance3 = null;
              if (null != stateNode3.containerInfo) {
                publicInstance3 = stateNode3.containerInfo.publicInstance;
              }
            }
            if (null >= publicInstance3) {
              tmp31 = globalThis;
              _Error = Error;
              str = "Expected to find a host node. This is a bug in React.";
              throw Error("Expected to find a host node. This is a bug in React.");
            } else {
              DOCUMENT_POSITION_CONTAINED_BY = publicInstance2.compareDocumentPosition(global);
              result1 = publicInstance3.compareDocumentPosition(global);
              tmp65 = globalThis;
              Node12 = globalThis.Node;
              tmp29 = DOCUMENT_POSITION_CONTAINED_BY & globalThis.Node.DOCUMENT_POSITION_CONTAINED_BY;
              if (!tmp29) {
                Node = globalThis.Node;
                tmp29 = result1 & globalThis.Node.DOCUMENT_POSITION_CONTAINED_BY;
              }
              Node2 = globalThis.Node;
              tmp30 = DOCUMENT_POSITION_CONTAINED_BY & globalThis.Node.DOCUMENT_POSITION_FOLLOWING;
              if (tmp30) {
                Node3 = globalThis.Node;
                tmp30 = result1 & globalThis.Node.DOCUMENT_POSITION_PRECEDING;
              }
              if (publicInstance2 < global) {
                if (publicInstance3 < global) {
                  if (!tmp29) {
                  }
                  return DOCUMENT_POSITION_CONTAINED_BY;
                }
              }
              Node4 = globalThis.Node;
              DOCUMENT_POSITION_CONTAINED_BY = globalThis.Node.DOCUMENT_POSITION_CONTAINED_BY;
            }
          }
        }
      }
      return;
    }
    getRootNode(global) {
      self = this;
      _return = this._fragmentFiber.return;
      tmp = null;
      if (null < _return) {
        tmp2 = _return;
        tmp = _return;
        while (3 < _return.tag) {
          tmp = _return;
          if (5 >= _return.tag) {
            break;
          } else {
            tmp = _return;
            if (27 >= _return.tag) {
              break;
            } else {
              _return = _return.return;
              tmp = null;
              if (null >= _return) {
                break;
              }
            }
          }
        }
      }
      if (null < tmp) {
        stateNode = tmp.stateNode;
        if (null <= stateNode.canonical) {
          if (null > stateNode.canonical.publicInstance) {
            tmp4 = closure_1_1;
            nativeTag = stateNode.canonical.nativeTag;
            viewConfig = stateNode.canonical.viewConfig;
            internalInstanceHandle = stateNode.canonical.internalInstanceHandle;
            publicRootInstance = stateNode.canonical.publicRootInstance;
            tmp5 = null;
            canonical = stateNode.canonical;
            createPublicInstance = closure_1_1.createPublicInstance;
            if (null != publicRootInstance) {
              tmp5 = publicRootInstance;
            }
            tmp6 = tmp4;
            tmp7 = nativeTag;
            tmp8 = viewConfig;
            tmp9 = internalInstanceHandle;
            tmp10 = tmp5;
            canonical.publicInstance = createPublicInstance(nativeTag, viewConfig, internalInstanceHandle, tmp5);
            stateNode.canonical.publicRootInstance = null;
          }
          publicInstance = stateNode.canonical.publicInstance;
        } else {
          publicInstance = null;
          if (null != stateNode.containerInfo) {
            publicInstance = stateNode.containerInfo.publicInstance;
          }
        }
        if (null >= publicInstance) {
          tmp12 = globalThis;
          _Error = Error;
          str = "Expected to find a host node. This is a bug in React.";
          throw Error("Expected to find a host node. This is a bug in React.");
        } else {
          tmp11 = global;
          self = publicInstance.getRootNode(global);
        }
      }
      return self;
    }
    getClientRects() {
      try {
      } catch (e) {
        items = [];
        self = this;
        sibling = this._fragmentFiber.child;
        tmp = closure_1_442;
        tmp2 = null;
        num = 27;
        num2 = 5;
        num3 = 22;
        num4 = 6;
        if (null >= sibling) {
        } else {
          while (true) {
            tmp3 = sibling;
            if (5 >= sibling.tag) {
            } else {
              if (27 >= sibling.tag) {
              }
              if (22 < sibling.tag) {
                if (5 >= sibling.tag) {
                } else {
                  if (27 >= sibling.tag) {
                  } else {
                    sibling2 = sibling.child;
                    flag2 = false;
                    if (null >= sibling2) {
                    } else {
                      while (true) {
                        tmp7 = sibling2;
                        if (5 >= sibling2.tag) {
                        } else {
                          if (27 >= sibling2.tag) {
                          }
                          if (22 < sibling2.tag) {
                            if (5 >= sibling2.tag) {
                            } else {
                              if (27 >= sibling2.tag) {
                              } else {
                                tmp11 = closure_1_105;
                                num5 = 0;
                                flag = false;
                                tmp12 = tmp;
                                tmp13 = items;
                                flag2 = true;
                                if (closure_1_105(sibling2.child, false, tmp, items, undefined, undefined)) {
                                  break;
                                }
                              }
                              break;
                            }
                          }
                          sibling2 = sibling2.sibling;
                          flag2 = false;
                          if (null >= sibling2) {
                            break;
                          }
                        }
                        tmp8 = sibling2;
                        tmp9 = items;
                        tmpResult = tmp(tmp7, items, undefined, undefined);
                      }
                    }
                    if (flag2) {
                      break;
                    }
                  }
                  break;
                }
              }
              sibling = sibling.sibling;
              if (null >= sibling) {
                break;
              }
            }
            tmp4 = sibling;
            tmp5 = items;
            tmpResult1 = tmp(tmp3, items, undefined, undefined);
          }
        }
        return items;
      }
      return;
    }
  }
  closure_129_438 = FragmentInstance;
  closure_129_439 = function observeChild() { /* body not rendered: F2312 */ };
  closure_129_440 = function unobserveChild() { /* body not rendered: F2313 */ };
  closure_129_441 = function collectChildren() { /* body not rendered: F2314 */ };
  closure_129_442 = function collectClientRects() { /* body not rendered: F2315 */ };
  closure_129_443 = function addFragmentHandleToFiber() { /* body not rendered: F2316 */ };
  closure_129_444 = function commitNewChildToFragmentInstance() { /* body not rendered: F2317 */ };
  closure_129_447 = function nativeOnUncaughtError() { /* body not rendered: F2318 */ };
  closure_129_448 = function nativeOnCaughtError() { /* body not rendered: F2319 */ };
  closure_129_449 = function nativeOnDefaultTransitionIndicator() { /* body not rendered: F2320 */ };
  const _module = require(4);
  const _module1 = require(53);
  closure_129_1 = _module1;
  const _module2 = require(50);
  const _module3 = require(138);
  closure_129_2 = Array.isArray;
  const __CLIENT_INTERNALS_DO_NOT_USE_OR_WARN_USERS_THEY_CANNOT_UPGRADE = _module2.__CLIENT_INTERNALS_DO_NOT_USE_OR_WARN_USERS_THEY_CANNOT_UPGRADE;
  closure_129_3 = __CLIENT_INTERNALS_DO_NOT_USE_OR_WARN_USERS_THEY_CANNOT_UPGRADE;
  closure_129_4 = assign;
  closure_129_8 = false;
  closure_129_12 = Symbol.for("react.element");
  closure_129_13 = Symbol.for("react.transitional.element");
  closure_129_14 = Symbol.for("react.portal");
  closure_129_15 = Symbol.for("react.fragment");
  closure_129_16 = Symbol.for("react.strict_mode");
  closure_129_17 = Symbol.for("react.profiler");
  closure_129_18 = Symbol.for("react.consumer");
  const forResult = Symbol.for("react.context");
  closure_129_19 = forResult;
  closure_129_20 = Symbol.for("react.forward_ref");
  closure_129_21 = Symbol.for("react.suspense");
  closure_129_22 = Symbol.for("react.suspense_list");
  closure_129_23 = Symbol.for("react.memo");
  closure_129_24 = Symbol.for("react.lazy");
  Symbol.for("react.scope");
  closure_129_25 = Symbol.for("react.activity");
  closure_129_26 = Symbol.for("react.legacy_hidden");
  Symbol.for("react.tracing_marker");
  closure_129_27 = Symbol.for("react.memo_cache_sentinel");
  closure_129_28 = Symbol.for("react.view_transition");
  closure_129_29 = Symbol.for("react.recoverable");
  closure_129_30 = Symbol.iterator;
  closure_129_31 = Symbol.for("react.optimistic_key");
  closure_129_32 = Symbol.for("react.client.reference");
  closure_129_34 = false;
  closure_129_35 = null;
  closure_129_36 = null;
  closure_129_37 = null;
  closure_129_38 = null;
  const obj = { preventDefault() { /* body not rendered: F2321 */ }, stopPropagation() { /* body not rendered: F2322 */ }, persist() { /* body not rendered: F2323 */ }, isPersistent: functionThatReturnsFalse, destructor() { /* body not rendered: F2324 */ } };
  assign(SyntheticEvent.prototype, obj);
  SyntheticEvent.Interface = { type: null, target: null, currentTarget() { /* body not rendered: F2325 */ }, eventPhase: null, bubbles: null, cancelable: null, timeStamp() { /* body not rendered: F2326 */ }, defaultPrevented: null, isTrusted: null };
  SyntheticEvent.extend = function extend() { /* body not rendered: F2327 */ };
  (function addEventPoolingTo() { /* body not rendered: F2069 */ })(SyntheticEvent);
  const obj11 = { touchHistory() { /* body not rendered: F2328 */ } };
  closure_129_47 = SyntheticEvent.extend(obj11);
  const items = ["topTouchStart"];
  const items1 = ["topTouchMove"];
  const items2 = ["topTouchCancel", "topTouchEnd"];
  const items3 = [];
  closure_129_48 = items3;
  const obj12 = { touchBank: items3, numberActiveTouches: 0, indexOfSingleActiveTouch: -1, mostRecentTimeStamp: 0 };
  closure_129_49 = obj12;
  closure_129_55 = { instrument() { /* body not rendered: F2329 */ }, recordTouchTrack() { /* body not rendered: F2330 */ }, touchHistory: obj12 };
  closure_129_56 = null;
  closure_129_57 = 0;
  const obj13 = { startShouldSetResponder: { phasedRegistrationNames: { bubbled: "onStartShouldSetResponder", captured: "onStartShouldSetResponderCapture" }, dependencies: items }, scrollShouldSetResponder: { phasedRegistrationNames: { bubbled: "onScrollShouldSetResponder", captured: "onScrollShouldSetResponderCapture" }, dependencies: ["topScroll"] }, selectionChangeShouldSetResponder: { phasedRegistrationNames: { bubbled: "onSelectionChangeShouldSetResponder", captured: "onSelectionChangeShouldSetResponderCapture" }, dependencies: ["topSelectionChange"] }, moveShouldSetResponder: { phasedRegistrationNames: { bubbled: "onMoveShouldSetResponder", captured: "onMoveShouldSetResponderCapture" }, dependencies: items1 }, responderStart: { registrationName: "onResponderStart", dependencies: items }, responderMove: { registrationName: "onResponderMove", dependencies: items1 }, responderEnd: { registrationName: "onResponderEnd", dependencies: items2 }, responderRelease: { registrationName: "onResponderRelease", dependencies: items2 }, responderTerminationRequest: { registrationName: "onResponderTerminationRequest", dependencies: [] }, responderGrant: { registrationName: "onResponderGrant", dependencies: [] }, responderReject: { registrationName: "onResponderReject", dependencies: [] }, responderTerminate: { registrationName: "onResponderTerminate", dependencies: [] } };
  closure_129_58 = obj13;
  const obj14 = { _getResponder() { /* body not rendered: F2331 */ }, eventTypes: obj13, extractEvents() { /* body not rendered: F2332 */ }, GlobalResponderHandler: null, injection: { injectGlobalResponderHandler() { /* body not rendered: F2333 */ } } };
  closure_129_63 = obj14;
  closure_129_64 = null;
  const obj15 = {};
  closure_129_65 = obj15;
  closure_129_66 = [];
  closure_129_67 = {};
  closure_129_68 = {};
  closure_129_69 = _module1.ReactNativeViewConfigRegistry.customBubblingEventTypes;
  closure_129_70 = _module1.ReactNativeViewConfigRegistry.customDirectEventTypes;
  const call = slice.call;
  const items4 = ["ResponderEventPlugin", "ReactNativeBridgeEventPlugin"];
  function recomputePluginOrdering() { /* body not rendered: F2078 */ }
  closure_129_64 = tmp2 == call ? slice() : call(items4);
  const result = recomputePluginOrdering();
  const obj16 = { ResponderEventPlugin: obj14, ReactNativeBridgeEventPlugin: { eventTypes: {}, extractEvents() { /* body not rendered: F2334 */ } } };
  let flag = false;
  let flag2 = false;
  const keys = Object.keys();
  if (keys !== undefined) {
    flag2 = flag;
    while (keys[tmp] !== undefined) {
      let tmp22 = tmp15;
      if (!obj16.hasOwnProperty(tmp15)) {
        continue;
      } else {
        let tmp16 = obj16[tmp15];
        if (!obj15.hasOwnProperty(tmp15)) {
          if (obj15[tmp15]) {
            let _Error = Error;
            let str = "`.";
            let str2 = "EventPluginRegistry: Cannot inject two different event plugins using the same name, `";
            throw Error("EventPluginRegistry: Cannot inject two different event plugins using the same name, `" + (tmp15 + "`."));
          } else {
            obj15[tmp15] = tmp16;
            flag = true;
            continue;
          }
        } else {
          flag = tmp14;
        }
        continue;
      }
      continue;
    }
  }
  if (flag2) {
    const result1 = recomputePluginOrdering();
  }
  function clz32Fallback() { /* body not rendered: F2087 */ }
  closure_129_75 = false;
  closure_129_77 = null;
  closure_129_79 = null;
  ({ unstable_scheduleCallback: closure_129_80, unstable_cancelCallback: closure_129_81, unstable_shouldYield: closure_129_82, unstable_requestPaint: closure_129_83, unstable_now: closure_129_84, unstable_ImmediatePriority: closure_129_85, unstable_UserBlockingPriority: closure_129_86, unstable_NormalPriority: closure_129_87, unstable_IdlePriority: closure_129_88, log: closure_129_89, unstable_setDisableYieldValue: closure_129_90 } = _module3);
  closure_129_91 = null;
  closure_129_92 = null;
  if (Math.clz32) {
    const _Math = Math;
    clz32Fallback = Math.clz32;
  }
  function is() { /* body not rendered: F2098 */ }
  closure_129_94 = clz32Fallback;
  closure_129_95 = Math.log;
  closure_129_96 = Math.LN2;
  closure_129_97 = 256;
  closure_129_98 = 262144;
  closure_129_99 = 4194304;
  closure_129_107 = [];
  closure_129_108 = -1;
  closure_129_109 = {};
  closure_129_110 = 0;
  if (typeof Object.is === "function") {
    const _Object = Object;
    is = Object.is;
  }
  closure_129_113 = is;
  function createCursor() { /* body not rendered: F2095 */ }
  closure_129_114 = typeof reportError === "function" ? reportError : (function() { /* body not rendered: F2335 */ });
  closure_129_115 = Object.prototype.hasOwnProperty;
  const weakMap = new WeakMap();
  closure_129_116 = weakMap;
  closure_129_118 = createCursor(null);
  closure_129_119 = createCursor(null);
  closure_129_120 = createCursor(null);
  closure_129_121 = createCursor(null);
  closure_129_125 = null;
  closure_129_126 = createCursor(null);
  closure_129_127 = null;
  closure_129_128 = null;
  function readContext() { /* body not rendered: F2105 */ }
  function createChildReconciler() { /* body not rendered: F2120 */ }
  function throwInvalidHookError() { /* body not rendered: F2132 */ }
  function use() { /* body not rendered: F2141 */ }
  function useMemoCache() { /* body not rendered: F2142 */ }
  function updateSyncExternalStore() { /* body not rendered: F2147 */ }
  function mountActionState() { /* body not rendered: F2157 */ }
  function updateActionState() { /* body not rendered: F2158 */ }
  function rerenderActionState() { /* body not rendered: F2161 */ }
  function updateRef() { /* body not rendered: F2163 */ }
  function updateEffect() { /* body not rendered: F2167 */ }
  function updateEvent() { /* body not rendered: F2168 */ }
  function updateInsertionEffect() { /* body not rendered: F2169 */ }
  function updateLayoutEffect() { /* body not rendered: F2170 */ }
  function updateImperativeHandle() { /* body not rendered: F2172 */ }
  function mountDebugValue() { /* body not rendered: F2173 */ }
  function updateCallback() { /* body not rendered: F2174 */ }
  function updateMemo() { /* body not rendered: F2175 */ }
  function useHostTransitionStatus() { /* body not rendered: F2178 */ }
  function updateId() { /* body not rendered: F2179 */ }
  function updateRefresh() { /* body not rendered: F2180 */ }
  closure_129_131 = typeof AbortController !== "undefined" ? AbortController : (() => { /* body not rendered: F2336 */ });
  ({ unstable_scheduleCallback: closure_129_132, unstable_NormalPriority: closure_129_133 } = _module3);
  closure_129_134 = { $$typeof: forResult, Consumer: null, Provider: null, _currentValue: null, _currentValue2: null, _threadCount: 0 };
  closure_129_136 = null;
  closure_129_139 = null;
  closure_129_140 = null;
  closure_129_141 = false;
  closure_129_142 = false;
  closure_129_143 = false;
  closure_129_144 = 0;
  closure_129_150 = null;
  closure_129_151 = 0;
  closure_129_152 = 0;
  closure_129_153 = null;
  closure_129_156 = __CLIENT_INTERNALS_DO_NOT_USE_OR_WARN_USERS_THEY_CANNOT_UPGRADE.S;
  __CLIENT_INTERNALS_DO_NOT_USE_OR_WARN_USERS_THEY_CANNOT_UPGRADE.S = function S() { /* body not rendered: F2337 */ };
  function rerenderReducer() { /* body not rendered: F2146 */ }
  function mountEffect() { /* body not rendered: F2166 */ }
  closure_129_157 = createCursor(null);
  closure_129_159 = Error("Suspense Exception: This is not a real error! It's an implementation detail of `use` to interrupt the current render. You must either rethrow it immediately, or move the `use` call outside of the `try/catch` block. Capturing without rethrowing will lead to unexpected behavior.\n\nTo handle async errors, wrap your component in an error boundary, or call the promise's `.catch` method and pass the result to `use`.");
  closure_129_160 = Error("Suspense Exception: This is not a real error, and should not leak into userspace. If you're seeing this, it's likely a bug in React.");
  closure_129_161 = Error("Suspense Exception: This is not a real error! It's an implementation detail of `useActionState` to interrupt the current render. You must either rethrow it immediately, or move the `useActionState` call outside of the `try/catch` block. Capturing without rethrowing will lead to unexpected behavior.\n\nTo handle async errors, wrap your component in an error boundary.");
  closure_129_162 = { then() { /* body not rendered: F2338 */ } };
  closure_129_166 = null;
  closure_129_167 = null;
  closure_129_168 = 0;
  closure_129_169 = createChildReconciler(true);
  closure_129_170 = createChildReconciler(false);
  closure_129_171 = [];
  closure_129_172 = 0;
  closure_129_173 = 0;
  closure_129_179 = false;
  closure_129_181 = false;
  closure_129_185 = createCursor(null);
  closure_129_186 = createCursor(0);
  closure_129_187 = createCursor(null);
  closure_129_188 = null;
  closure_129_190 = createCursor(0);
  closure_129_192 = 0;
  closure_129_193 = null;
  closure_129_194 = null;
  closure_129_195 = null;
  closure_129_196 = false;
  closure_129_197 = false;
  closure_129_198 = false;
  closure_129_199 = 0;
  closure_129_200 = null;
  closure_129_201 = 0;
  closure_129_238 = { readContext, use, useCallback: throwInvalidHookError, useContext: throwInvalidHookError, useEffect: throwInvalidHookError, useImperativeHandle: throwInvalidHookError, useLayoutEffect: throwInvalidHookError, useInsertionEffect: throwInvalidHookError, useMemo: throwInvalidHookError, useReducer: throwInvalidHookError, useRef: throwInvalidHookError, useState: throwInvalidHookError, useDebugValue: throwInvalidHookError, useDeferredValue: throwInvalidHookError, useTransition: throwInvalidHookError, useSyncExternalStore: throwInvalidHookError, useId: throwInvalidHookError, useHostTransitionStatus: throwInvalidHookError, useFormState: throwInvalidHookError, useActionState: throwInvalidHookError, useOptimistic: throwInvalidHookError, useMemoCache: throwInvalidHookError, useCacheRefresh: throwInvalidHookError, useEffectEvent: throwInvalidHookError };
  closure_129_239 = { readContext, use, useCallback() { /* body not rendered: F2339 */ }, useContext: readContext, useEffect: mountEffect, useImperativeHandle() { /* body not rendered: F2340 */ }, useLayoutEffect() { /* body not rendered: F2341 */ }, useInsertionEffect() { /* body not rendered: F2342 */ }, useMemo() { /* body not rendered: F2343 */ }, useReducer() { /* body not rendered: F2344 */ }, useRef() { /* body not rendered: F2345 */ }, useState() { /* body not rendered: F2346 */ }, useDebugValue: mountDebugValue, useDeferredValue() { /* body not rendered: F2347 */ }, useTransition() { /* body not rendered: F2348 */ }, useSyncExternalStore() { /* body not rendered: F2349 */ }, useId() { /* body not rendered: F2350 */ }, useHostTransitionStatus, useFormState: mountActionState, useActionState: mountActionState, useOptimistic() { /* body not rendered: F2351 */ }, useMemoCache, useCacheRefresh() { /* body not rendered: F2352 */ }, useEffectEvent() { /* body not rendered: F2353 */ } };
  closure_129_240 = { readContext, use, useCallback: updateCallback, useContext: readContext, useEffect: updateEffect, useImperativeHandle: updateImperativeHandle, useInsertionEffect: updateInsertionEffect, useLayoutEffect: updateLayoutEffect, useMemo: updateMemo, useReducer: updateReducer, useRef: updateRef, useState() { /* body not rendered: F2354 */ }, useDebugValue: mountDebugValue, useDeferredValue() { /* body not rendered: F2355 */ }, useTransition() { /* body not rendered: F2356 */ }, useSyncExternalStore: updateSyncExternalStore, useId: updateId, useHostTransitionStatus, useFormState: updateActionState, useActionState: updateActionState, useOptimistic() { /* body not rendered: F2357 */ }, useMemoCache, useCacheRefresh: updateRefresh, useEffectEvent: updateEvent };
  closure_129_241 = { readContext, use, useCallback: updateCallback, useContext: readContext, useEffect: updateEffect, useImperativeHandle: updateImperativeHandle, useInsertionEffect: updateInsertionEffect, useLayoutEffect: updateLayoutEffect, useMemo: updateMemo, useReducer: rerenderReducer, useRef: updateRef, useState() { /* body not rendered: F2358 */ }, useDebugValue: mountDebugValue, useDeferredValue() { /* body not rendered: F2359 */ }, useTransition() { /* body not rendered: F2360 */ }, useSyncExternalStore: updateSyncExternalStore, useId: updateId, useHostTransitionStatus, useFormState: rerenderActionState, useActionState: rerenderActionState, useOptimistic() { /* body not rendered: F2361 */ }, useMemoCache, useCacheRefresh: updateRefresh, useEffectEvent: updateEvent };
  closure_129_242 = { enqueueSetState() { /* body not rendered: F2362 */ }, enqueueReplaceState() { /* body not rendered: F2363 */ }, enqueueForceUpdate() { /* body not rendered: F2364 */ } };
  closure_129_251 = Error("This is not a real error. It's an implementation detail of React's selective hydration feature. If this leaks into userspace, it's a bug in React. Please file an issue.");
  closure_129_252 = false;
  closure_129_262 = { dehydrated: null, treeContext: null, retryLane: 0, hydrationErrors: null };
  closure_129_277 = false;
  closure_129_286 = false;
  closure_129_287 = null;
  closure_129_288 = null;
  closure_129_298 = false;
  closure_129_299 = false;
  closure_129_300 = typeof WeakSet === "function" ? WeakSet : Set;
  closure_129_301 = null;
  closure_129_302 = false;
  closure_129_323 = 8192;
  closure_129_328 = { getCacheForType() { /* body not rendered: F2365 */ }, cacheSignal() { /* body not rendered: F2366 */ } };
  closure_129_329 = typeof WeakMap === "function" ? WeakMap : Map;
  closure_129_330 = 0;
  closure_129_331 = null;
  closure_129_332 = null;
  closure_129_333 = 0;
  closure_129_334 = 0;
  closure_129_335 = null;
  closure_129_336 = false;
  closure_129_337 = false;
  closure_129_338 = false;
  closure_129_339 = 0;
  closure_129_340 = 0;
  closure_129_341 = 0;
  closure_129_342 = 0;
  closure_129_343 = 0;
  closure_129_344 = 0;
  closure_129_345 = 0;
  closure_129_346 = null;
  closure_129_347 = null;
  closure_129_348 = false;
  closure_129_349 = 0;
  closure_129_350 = 0;
  closure_129_351 = Infinity;
  closure_129_352 = null;
  closure_129_353 = null;
  closure_129_354 = 0;
  closure_129_355 = null;
  closure_129_356 = null;
  closure_129_357 = 0;
  closure_129_358 = 0;
  closure_129_359 = null;
  closure_129_360 = null;
  closure_129_361 = null;
  closure_129_362 = null;
  closure_129_363 = null;
  closure_129_364 = 0;
  closure_129_365 = null;
  closure_129_411 = _module1.fabricUIManager.createViewTransitionInstance;
  closure_129_412 = _module1.fabricUIManager.startViewTransition;
  closure_129_413 = _module1.fabricUIManager.startViewTransitionReadyFinished;
  closure_129_418 = _module1.fabricUIManager.createNode;
  closure_129_419 = _module1.fabricUIManager.cloneNodeWithNewChildren;
  closure_129_420 = _module1.fabricUIManager.cloneNodeWithNewChildrenAndProps;
  closure_129_421 = _module1.fabricUIManager.cloneNodeWithNewProps;
  closure_129_422 = _module1.fabricUIManager.createChildSet;
  closure_129_423 = _module1.fabricUIManager.appendChild;
  closure_129_424 = _module1.fabricUIManager.appendChildToSet;
  closure_129_425 = _module1.fabricUIManager.completeRoot;
  closure_129_426 = _module1.fabricUIManager.unstable_DiscreteEventPriority;
  closure_129_427 = _module1.fabricUIManager.unstable_ContinuousEventPriority;
  closure_129_428 = _module1.fabricUIManager.unstable_IdleEventPriority;
  closure_129_429 = _module1.fabricUIManager.unstable_getCurrentEventPriority;
  closure_129_430 = _module1.fabricUIManager.suspendOnActiveViewTransition;
  const obj17 = { getInspectorDataForInstance: "type", getInspectorDataForViewAtPoint: "mark" };
  obj17.getInspectorDataForViewAtPoint = function getInspectorDataForViewAtPoint() { /* body not rendered: F2367 */ };
  closure_129_431 = _module1.ReactNativeViewConfigRegistry.get;
  closure_129_432 = 2;
  if (_module1.fabricUIManager.registerEventHandler) {
    _module1.fabricUIManager.registerEventHandler(function dispatchEvent() { /* body not rendered: F2085 */ });
  }
  closure_129_433 = { isInAParentText: true };
  closure_129_435 = 0;
  let _queueMicrotask = setTimeout;
  closure_129_436 = setTimeout;
  closure_129_437 = clearTimeout;
  closure_129_445 = { $$typeof: forResult, Provider: null, Consumer: null, _currentValue: null, _currentValue2: null, _threadCount: 0 };
  if (typeof queueMicrotask === "function") {
    _queueMicrotask = queueMicrotask;
  }
  closure_129_446 = _queueMicrotask;
  closure_129_36 = function getFiberCurrentPropsFromNode$1() { /* body not rendered: F2373 */ };
  closure_129_37 = function getInstanceFromNode$1() { /* body not rendered: F2374 */ };
  closure_129_38 = function getNodeFromInstance$1() { /* body not rendered: F2375 */ };
  const injection = obj14.injection;
  const obj18 = { onChange() { /* body not rendered: F2376 */ } };
  const result2 = injection.injectGlobalResponderHandler(obj18);
  if (typeof _module1.ReactFiberErrorDialog.showErrorDialog !== "function") {
    const _Error2 = Error;
    throw Error("Expected ReactFiberErrorDialog.showErrorDialog to be a function.");
  } else {
    closure_129_74 = function batchedUpdatesImpl() { /* body not rendered: F2377 */ };
    const _Map = Map;
    const self = this;
    const self2 = this;
    const map = new Map();
    closure_129_450 = map;
    const obj19 = { bundleType: 0, version: "19.3.0", rendererPackageName: "react-native-renderer", currentDispatcherRef: null, reconcilerVersion: "19.3.0" };
    obj19.currentDispatcherRef = __CLIENT_INTERNALS_DO_NOT_USE_OR_WARN_USERS_THEY_CANNOT_UPGRADE;
    obj19.rendererConfig = obj17;
    if (typeof globalThis.__REACT_DEVTOOLS_GLOBAL_HOOK__ !== "undefined") {
      const __REACT_DEVTOOLS_GLOBAL_HOOK__2 = globalThis.__REACT_DEVTOOLS_GLOBAL_HOOK__;
      if (!globalThis.__REACT_DEVTOOLS_GLOBAL_HOOK__.isDisabled) {
        if (__REACT_DEVTOOLS_GLOBAL_HOOK__2.supportsFiber) {
          closure_129_91 = __REACT_DEVTOOLS_GLOBAL_HOOK__2.inject(obj19);
          closure_129_92 = __REACT_DEVTOOLS_GLOBAL_HOOK__2;
        }
      }
    }
    exports.createPortal = function createPortal() { /* body not rendered: F2378 */ };
    exports.dispatchCommand = function dispatchCommand() { /* body not rendered: F2379 */ };
    exports.findHostInstance_DEPRECATED = function findHostInstance_DEPRECATED() { /* body not rendered: F2380 */ };
    class SyntheticEvent {
      constructor(global, require, importDefault, importAll) {
        self = this;
        this.dispatchConfig = global;
        this._targetInst = require;
        this.nativeEvent = importDefault;
        this._dispatchListeners = null;
        this._dispatchInstances = null;
        Interface = this.constructor.Interface;
        for (const key10012 in Interface) {
          tmp2 = key10012;
          if (!Interface.hasOwnProperty(key10012)) {
            continue;
          } else {
            tmp = Interface[key10012];
            if (tmp) {
              self[key10012] = tmp(importDefault);
              continue;
            } else {
              if ("target" >= key10012) {
                self.target = importAll;
                continue;
              } else {
                self[key10012] = importDefault[key10012];
                continue;
              }
              continue;
            }
            continue;
          }
          continue;
        }
        if (null <= importDefault.defaultPrevented) {
          defaultPrevented = importDefault.defaultPrevented;
        } else {
          flag = false;
          defaultPrevented = false === importDefault.returnValue;
        }
        self.isDefaultPrevented = defaultPrevented ? closure_1_42 : closure_1_43;
        self.isPropagationStopped = closure_1_43;
        return self;
      }
    }
    exports.getNodeFromInternalInstanceHandle = function getNodeFromInternalInstanceHandle() { /* body not rendered: F2382 */ };
    exports.getPublicInstanceFromInternalInstanceHandle = function getPublicInstanceFromInternalInstanceHandle() { /* body not rendered: F2383 */ };
    exports.getPublicInstanceFromRootTag = function getPublicInstanceFromRootTag() { /* body not rendered: F2384 */ };
    exports.isChildPublicInstance = function isChildPublicInstance() { /* body not rendered: F2385 */ };
    exports.render = function render() { /* body not rendered: F2386 */ };
    exports.sendAccessibilityEvent = function sendAccessibilityEvent() { /* body not rendered: F2387 */ };
    exports.stopSurface = function stopSurface() { /* body not rendered: F2388 */ };
    exports.unmountComponentAtNode = function unmountComponentAtNode() { /* body not rendered: F2389 */ };
  }
}
