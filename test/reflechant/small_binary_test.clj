(ns reflechant.small-binary-test
  (:require [clojure.test :refer [deftest is testing]]
            [reflechant.small-binary :as sut])) ; system under test

(deftest a-test
  (testing "I pass."
    (is (= 1 1))))
