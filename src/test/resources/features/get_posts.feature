#language: en
Feature: Consultar posts desde JSONPlaceholder

  Scenario: Obtener la lista de posts
    Given que el actor quiere consultar los posts
    When el actor ejecuta la petición GET a "/posts"
    Then la respuesta debe tener código 200
    And debe contener al menos un post