package com.github.shvetsovaTatyana.vkEducation.ruStore.domain

interface ApplicationsRepository {
  suspend  fun  getAllApplications(): List<ApplicationEntities>
}